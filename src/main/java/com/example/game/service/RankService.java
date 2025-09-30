package com.example.game.service;

import com.example.game.domain.Rank;
import com.example.game.repo.RankRepo;
import com.example.game.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.*;

@Service @RequiredArgsConstructor
public class RankService {
    private final RankRepo rankRepo;
    private final UserRepo userRepo;

    @Transactional
    public void addScore(long userId, String season, double delta) {
        var r = rankRepo.findByUserIdAndSeason(userId, season)
                .orElseGet(() -> rankRepo.save(Rank.builder()
                        .user(userRepo.getReferenceById(userId))
                        .season(season)
                        .score(0)
                        .updatedAt(Instant.now())
                        .build()));
        r.setScore(r.getScore() + delta);
        r.setUpdatedAt(Instant.now());
    }

    @Transactional(readOnly = true)
    public Map<String,Object> me(long userId, String season) {
        var opt = rankRepo.findByUserIdAndSeason(userId, season);
        double score = opt.map(Rank::getScore).orElse(0.0);
        // 간단 랭크 계산: top50에서 찾아보고, 없으면 전체 추정은 생략
        var top = rankRepo.findTop50BySeasonOrderByScoreDesc(season);
        Integer rank = null;
        for (int i=0;i<top.size();i++) if (Objects.equals(top.get(i).getUser().getId(), userId)) { rank=i+1; break; }
        return Map.of("userId", userId, "season", season, "score", score, "rank", rank);
    }

    @Transactional(readOnly = true)
    public List<Map<String,Object>> top(String season, int limit) {
        var list = rankRepo.findTop50BySeasonOrderByScoreDesc(season);
        list = list.size() > limit ? list.subList(0, limit) : list;
        List<Map<String,Object>> out = new ArrayList<>();
        int i = 1;
        for (var r : list) {
            out.add(Map.of("rank", i++, "userId", r.getUser().getId(),
                    "nickname", r.getUser().getNickname(), "score", r.getScore()));
        }
        return out;
    }
}
