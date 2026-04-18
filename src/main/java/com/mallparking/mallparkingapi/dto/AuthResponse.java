package com.mallparking.mallparkingapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private Long userId;
    private String fullName;
    private String email;
    private String role;
    private String accessToken;
    private String refreshToken;
}