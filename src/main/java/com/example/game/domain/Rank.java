package com.example.game.domain;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name="ranks", uniqueConstraints=@UniqueConstraint(columnNames={"user_id","season"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Rank {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="user_id")
    private User user;

    @Column(nullable = false) private String season;
    @Column(nullable = false) private double score;
    @Column(nullable = false) private Instant updatedAt;
}
