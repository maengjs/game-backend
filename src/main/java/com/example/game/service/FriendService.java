package com.example.game.service;

import com.example.game.domain.*;
import com.example.game.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.*;

@Service @RequiredArgsConstructor
public class FriendService {
    private final UserRepo userRepo;
    private final FriendRequestRepo reqRepo;
    private final FriendshipRepo frRepo;

    @Transactional
    public void ensureUser(long id, String nicknameIfCreate) {
        userRepo.findById(id).orElseGet(() ->
                userRepo.save(User.builder().id(id).nickname(nicknameIfCreate).build()));
    }

    @Transactional
    public long request(long me, long to) {
        if (me == to) throw new IllegalArgumentException("cannot add self");
        // 항상 작은 id가 A가 되도록 정렬(친구 테이블용)
        long a = Math.min(me, to), b = Math.max(me, to);
        if (frRepo.existsByUserAIdAndUserBId(a, b)) return -1; // 이미 친구

        reqRepo.findByRequesterIdAndAddresseeId(me, to).ifPresent(fr -> {
            if (fr.getStatus()== FriendRequest.Status.PENDING)
                throw new IllegalStateException("already requested");
        });

        var r = FriendRequest.builder()
                .requester(userRepo.getReferenceById(me))
                .addressee(userRepo.getReferenceById(to))
                .status(FriendRequest.Status.PENDING)
                .createdAt(Instant.now())
                .build();
        reqRepo.save(r);
        return r.getId();
    }

    @Transactional
    public void respond(long me, long requestId, String action) {
        var fr = reqRepo.findById(requestId).orElseThrow();
        if (!Objects.equals(fr.getAddressee().getId(), me))
            throw new IllegalStateException("not your request");

        switch (action) {
            case "ACCEPT" -> {
                fr.setStatus(FriendRequest.Status.ACCEPTED);
                long a = Math.min(fr.getRequester().getId(), fr.getAddressee().getId());
                long b = Math.max(fr.getRequester().getId(), fr.getAddressee().getId());
                frRepo.save(Friendship.builder()
                        .userA(userRepo.getReferenceById(a))
                        .userB(userRepo.getReferenceById(b))
                        .since(Instant.now()).build());
            }
            case "DECLINE" -> fr.setStatus(FriendRequest.Status.DECLINED);
            default -> throw new IllegalArgumentException("action must be ACCEPT or DECLINE");
        }
    }

    @Transactional(readOnly = true)
    public List<Map<String,Object>> list(long me) {
        var list = frRepo.findAllOfUser(me);
        List<Map<String,Object>> out = new ArrayList<>();
        for (var f : list) {
            var other = Objects.equals(f.getUserA().getId(), me) ? f.getUserB() : f.getUserA();
            out.add(Map.of("userId", other.getId(), "nickname", other.getNickname(), "since", f.getSince()));
        }
        return out;
    }
}
