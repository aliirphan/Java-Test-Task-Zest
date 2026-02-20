package com.ZEST.JAVA.TEST.service;

import com.ZEST.JAVA.TEST.config.JwtProperties;
import com.ZEST.JAVA.TEST.entities.RefreshToken;
import com.ZEST.JAVA.TEST.entities.User;
import com.ZEST.JAVA.TEST.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtProperties jwtProperties;

    public RefreshToken createRefreshToken(User user) {

        RefreshToken refreshToken = RefreshToken.builder()
                .token(UUID.randomUUID().toString())
                .expiryDate(LocalDateTime.now()
                        .plusSeconds(jwtProperties.getRefreshTokenExpiration() / 1000))
                .user(user)
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyAndRotate(String token) {

        RefreshToken existing = refreshTokenRepository
                .findByToken(token)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (existing.getExpiryDate().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(existing);
            throw new RuntimeException("Refresh token expired");
        }

        refreshTokenRepository.delete(existing);

        return createRefreshToken(existing.getUser());
    }
}


