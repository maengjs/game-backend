package com.example.game.repo;

import com.example.game.domain.FriendRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FriendRequestRepo extends JpaRepository<FriendRequest, Long> {
    Optional<FriendRequest> findByRequesterIdAndAddresseeId(Long r, Long a);
    List<FriendRequest> findByAddresseeIdAndStatus(Long userId, FriendRequest.Status status);
}
