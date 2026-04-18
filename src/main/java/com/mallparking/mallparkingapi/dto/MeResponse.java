package com.mallparking.mallparkingapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class MeResponse {
    private Long userId;
    private String fullName;
    private String email;
    private String role;
    private String status;
}