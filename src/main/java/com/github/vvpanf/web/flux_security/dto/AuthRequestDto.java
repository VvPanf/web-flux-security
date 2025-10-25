package com.github.vvpanf.web.flux_security.dto;

import lombok.Data;

@Data
public class AuthRequestDto {
    private String username;
    private String password;
}
