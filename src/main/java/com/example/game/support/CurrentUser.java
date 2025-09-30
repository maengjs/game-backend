package com.example.game.support;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {
    private final HttpServletRequest req;
    public CurrentUser(HttpServletRequest req) { this.req = req; }
    public long id() {
        String h = req.getHeader("X-User-Id");
        if (h == null) throw new IllegalStateException("X-User-Id header required");
        return Long.parseLong(h);
    }
}
