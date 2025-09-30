package com.example.game.repo;

import com.example.game.domain.Rank;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RankRepo extends JpaRepository<Rank, Long> {
    Optional<Rank> findByUserIdAndSeason(Long uid, String season);
    List<Rank> findTop50BySeasonOrderByScoreDesc(String season);
}
