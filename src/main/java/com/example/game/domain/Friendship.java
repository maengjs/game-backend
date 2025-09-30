package com.example.game.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="friendships",
        uniqueConstraints = @UniqueConstraint(columnNames={"user_a_id","user_b_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Friendship {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="user_a_id")
    private User userA;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="user_b_id")
    private User userB;

    @Column(nullable = false) private Instant since;
}
