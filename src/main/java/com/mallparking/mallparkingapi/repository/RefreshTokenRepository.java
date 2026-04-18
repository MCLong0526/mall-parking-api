package com.mallparking.mallparkingapi.repository;

import com.mallparking.mallparkingapi.entity.RefreshToken;
import com.mallparking.mallparkingapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByTokenAndIsRevokedFalse(String token);
    List<RefreshToken> findByUserAndIsRevokedFalse(User user);
}