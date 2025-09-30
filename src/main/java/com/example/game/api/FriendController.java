package com.example.game.api;

import com.example.game.service.FriendService;
import com.example.game.support.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/friends") @RequiredArgsConstructor
public class FriendController {
    private final FriendService svc;
    private final CurrentUser me;

    // 테스트 편의를 위해 사용자 자동 생성
    @PostMapping("/ensure")
    public Map<String,Object> ensure(@RequestParam long userId, @RequestParam String nickname) {
        svc.ensureUser(userId, nickname);
        return Map.of("ok", true);
    }

    @PostMapping("/request")
    public Map<String,Object> request(@RequestParam long toUserId) {
        long id = svc.request(me.id(), toUserId);
        return Map.of("requestId", id);
    }

    @PostMapping("/respond")
    public Map<String,Object> respond(@RequestParam long requestId, @RequestParam String action) {
        svc.respond(me.id(), requestId, action);
        return Map.of("ok", true);
    }

    @GetMapping("/list")
    public List<Map<String,Object>> list() {
        return svc.list(me.id());
    }
}
