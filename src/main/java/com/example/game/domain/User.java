package com.example.game.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id
    private Long id;  // <-- 여기서 @GeneratedValue 제거
    private String nickname;
}
