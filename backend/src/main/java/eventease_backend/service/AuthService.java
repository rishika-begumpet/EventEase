package eventease_backend.service;

import eventease_backend.dto.LoginRequest;
import eventease_backend.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}