package com.expense.project.service;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.expense.project.domain.Role;
import com.expense.project.domain.User;
import com.expense.project.dto.AuthRequest;
import com.expense.project.dto.AuthResponse;
import com.expense.project.dto.RegisterRequest;
import com.expense.project.repo.RoleRepository;
import com.expense.project.repo.UserRepository;
import com.expense.project.security.JwtUtil;

import jakarta.transaction.Transactional;

@Service
public class AuthService {
    private final AuthenticationManager am;
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder enc;
    private final JwtUtil jwt;

    public AuthService(AuthenticationManager am, UserRepository users, RoleRepository roles, PasswordEncoder enc,
            JwtUtil jwt) {
        this.am = am;
        this.users = users;
        this.roles = roles;
        this.enc = enc;
        this.jwt = jwt;
    }

    @Transactional
    public User register(RegisterRequest r) {
        if (users.findByEmail(r.getEmail()).isPresent())
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email exists");
        User u = new User();
        u.setId(UUID.randomUUID().toString());
        u.setEmail(r.getEmail());
        u.setName(r.getName());
        u.setPassword(enc.encode(r.getPassword()));
        Role role = roles.findByName((r.getRole() != null && r.getRole().equalsIgnoreCase("Admin")) ? "ADMIN" : "USER")
                .orElseThrow();
        u.getRoles().add(role);
        return users.save(u);
    }

    public AuthResponse login(AuthRequest req) {
        am.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        User u = users.findByEmail(req.getEmail()).orElseThrow();
        String role = u.getRoles().stream().map(Role::getName).findFirst().orElse("USER");
        String token = jwt.generate(u.getEmail(),
                List.of(new SimpleGrantedAuthority("ROLE_" + role)));
        return new AuthResponse(token, u.getId(), u.getEmail(), u.getName(), role);
    }
}
