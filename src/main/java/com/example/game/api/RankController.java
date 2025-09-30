package com.example.game.api;

import com.example.game.service.RankService;
import com.example.game.support.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/rank") @RequiredArgsConstructor
public class RankController {
    private final RankService svc;
    private final CurrentUser me;

    @PostMapping("/add")
    public Map<String,Object> add(@RequestParam String season, @RequestParam double delta) {
        svc.addScore(me.id(), season, delta);
        return Map.of("ok", true);
    }

    @GetMapping("/me")
    public Map<String,Object> me(@RequestParam String season) {
        return svc.me(me.id(), season);
    }

    @GetMapping("/top")
    public List<Map<String,Object>> top(@RequestParam String season,
                                        @RequestParam(defaultValue = "10") int limit) {
        return svc.top(season, limit);
    }
}
