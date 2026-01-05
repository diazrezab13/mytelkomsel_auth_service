package com.mytelkomsel.auth_service.config;

import com.mytelkomsel.auth_service.dto.AuthData;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class DataStore {
    public static Map<String, AuthData> userStorage = new ConcurrentHashMap<>();
    public static Map<String, String> otpStorage = new ConcurrentHashMap<>();

    static {
        userStorage.put("0812345678", new AuthData("token-1", "Ahmad Dani", "0812345678"));
        userStorage.put("0811111111", new AuthData("token-2", "Budi Doremi", "0811111111"));
    }
}