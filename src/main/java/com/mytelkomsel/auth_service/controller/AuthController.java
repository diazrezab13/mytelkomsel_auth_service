package com.mytelkomsel.auth_service.controller;

import com.mytelkomsel.auth_service.config.DataStore;
import com.mytelkomsel.auth_service.dto.*;
import lombok.extern.slf4j.Slf4j; // Import ini

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
@Slf4j
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<WebResponse<String>> login(@RequestBody LoginRequest request) {

        if (!DataStore.userStorage.containsKey(request.getPhone())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new WebResponse<>(401, "UNAUTHORIZED", "Nomor HP tidak terdaftar di sistem kami", null));
        }

        String randomOtp = String.valueOf((int) (Math.random() * 9000) + 1000);

        DataStore.otpStorage.put(request.getPhone(), randomOtp);

        log.info("[OTP GENERATED] Nomor: {} | OTP: {}", request.getPhone(), randomOtp);
        return ResponseEntity.ok(new WebResponse<>(200, "OK", "OTP Terkirim", request.getPhone()));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<WebResponse<AuthData>> verifyOtp(@RequestBody OtpRequest request) {
        String phone = request.getPhone().trim();
        String inputOtp = request.getOtpCode();

        log.info("[REQUEST] Verify OTP - Phone: {}, Input: {}", phone, inputOtp);

        String validOtp = DataStore.otpStorage.get(phone);
        if (validOtp == null || !validOtp.equals(inputOtp)) {
            log.warn("[FAILED] OTP salah atau expired untuk nomor: {}", phone);
            return ResponseEntity.status(401)
                    .body(new WebResponse<>(401, "UNAUTHORIZED", "Kode OTP salah!", null));
        }

        DataStore.otpStorage.remove(phone);

        AuthData user = DataStore.userStorage.get(phone);
        return ResponseEntity.ok(new WebResponse<>(200, "OK", "Login Berhasil", user));
    }
}