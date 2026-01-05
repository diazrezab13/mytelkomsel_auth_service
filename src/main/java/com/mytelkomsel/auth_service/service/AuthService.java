package com.mytelkomsel.auth_service.service;

import com.mytelkomsel.auth_service.dto.AuthResponse;
import com.mytelkomsel.auth_service.dto.LoginRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public AuthResponse authenticate(LoginRequest request) {
        // Simulasi: Jika nomor berawalan 08, anggap berhasil
        if (request.getPhone() != null && request.getPhone().startsWith("08")) {
            return new AuthResponse(
                "mock-jwt-token-" + System.currentTimeMillis(),
                "Ahmad Dani",
                request.getPhone(),
                "Login Berhasil"
            );
        }
        return null;
    }
}