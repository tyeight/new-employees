package com.projectgpx.newemployees.auth;

import com.projectgpx.newemployees.auth.dto.AuthResponse;
import com.projectgpx.newemployees.auth.dto.LoginRequest;
import com.projectgpx.newemployees.auth.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserRepository userRepository;
    private final AuthService authService;

    public AuthController(UserRepository userRepository, AuthService authService) {
        this.userRepository = userRepository;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return new ResponseEntity<>(new AuthResponse(false, "Email já cadastrado"), HttpStatus.CONFLICT);
        }
        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return new ResponseEntity<>(new AuthResponse(false, "Senhas não coincidem"), HttpStatus.BAD_REQUEST);
        }
        User u = new User();
        u.setEmail(request.getEmail());
        u.setPasswordHash(authService.hashPassword(request.getPassword()));
        userRepository.save(u);
        return ResponseEntity.ok(new AuthResponse(true, "Cadastro realizado"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return userRepository.findByEmail(request.getEmail())
                .map(u -> {
                    if (authService.matches(request.getPassword(), u.getPasswordHash())) {
                        return ResponseEntity.ok(new AuthResponse(true, "Login autorizado"));
                    }
                    return new ResponseEntity<>(new AuthResponse(false, "Credenciais inválidas"), HttpStatus.UNAUTHORIZED);
                })
                .orElseGet(() -> new ResponseEntity<>(new AuthResponse(false, "Usuário não encontrado"), HttpStatus.NOT_FOUND));
    }
}