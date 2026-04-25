package com.shopflow.shopflowbackend.service;

import com.shopflow.shopflowbackend.dto.request.LoginRequest;
import com.shopflow.shopflowbackend.dto.request.RegisterRequest;
import com.shopflow.shopflowbackend.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
