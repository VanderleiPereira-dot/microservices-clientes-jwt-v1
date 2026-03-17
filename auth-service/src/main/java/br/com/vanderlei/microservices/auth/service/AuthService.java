package br.com.vanderlei.microservices.auth.service;

import br.com.vanderlei.microservices.auth.api.AuthResponse;
import br.com.vanderlei.microservices.auth.api.LoginRequest;
import br.com.vanderlei.microservices.auth.api.RegisterRequest;
import br.com.vanderlei.microservices.auth.domain.AppUser;
import br.com.vanderlei.microservices.auth.repository.AppUserRepository;
import br.com.vanderlei.microservices.common.security.JwtTokenService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    private final AppUserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthService(AppUserRepository repository,
                       PasswordEncoder passwordEncoder,
                       JwtTokenService jwtTokenService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtTokenService = jwtTokenService;
    }

    @Transactional
    public void register(RegisterRequest request) {
        if (repository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuario ja existe");
        }

        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole().toUpperCase());
        repository.save(user);
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        AppUser user = repository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais invalidas"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciais invalidas");
        }

        return new AuthResponse(jwtTokenService.generateToken(user.getUsername(), user.getRole()));
    }
}
