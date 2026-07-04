package com.example.demo.loginResponseDTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private String role;
    private Long userId;

    public LoginResponse(
            String token) {

        this.token = token;
    }


}
