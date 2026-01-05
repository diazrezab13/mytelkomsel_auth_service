package com.mytelkomsel.auth_service.dto;
import lombok.Data;

@Data
public class OtpRequest {
    private String phone;
    private String otpCode;
}