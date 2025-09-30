package com.example.game.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="friend_requests",
        uniqueConstraints = @UniqueConstraint(columnNames = {"requester_id","addressee_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class FriendRequest {
    public enum Status { PENDING, ACCEPTED, DECLINED }

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="requester_id")
    private User requester;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="addressee_id")
    private User addressee;

    @Enumerated(EnumType.STRING) @Column(nullable = false)
    private Status status;

    @Column(nullable = false)
    private Instant createdAt;
}
