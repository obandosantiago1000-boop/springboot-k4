package com.santyago.projectsanty.auth;

import com.santyago.projectsanty.config.JwtFilter;
import com.santyago.projectsanty.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final JwtService jwtService;

    //http://localhost:8080/auth/login?username=admin&password=1234
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        if (request.username().equals("admin")
                && request.password().equals("1234")) {
            String token = jwtService.generateToken(request.username());
            return Map.of("token", token);
        }
        throw new RuntimeException("Credenciales invalidas!");
    }
}