package com.mytelkomsel.auth_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthData {
    private String token;
    private String name;
    private String phone;
}