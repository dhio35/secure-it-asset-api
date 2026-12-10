package id.co.bni.secure_it_asset_api.controller;

import id.co.bni.secure_it_asset_api.dto.LoginRequest;
import id.co.bni.secure_it_asset_api.dto.LoginResponse;
import id.co.bni.secure_it_asset_api.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        try {
            String token = authService.login(
                    request.getUsername(),
                    request.getPassword()
            );

            return new LoginResponse(token);

        } catch (org.springframework.security.core.AuthenticationException e) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid username or password"
            );
        }
    }
}