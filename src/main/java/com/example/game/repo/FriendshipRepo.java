package com.example.game.repo;

import com.example.game.domain.Friendship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface FriendshipRepo extends JpaRepository<Friendship, Long> {
    @Query("select f from Friendship f where (f.userA.id=:uid or f.userB.id=:uid)")
    List<Friendship> findAllOfUser(Long uid);

    boolean existsByUserAIdAndUserBId(Long a, Long b);
}
