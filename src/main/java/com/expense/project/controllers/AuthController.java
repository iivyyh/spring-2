package com.expense.project.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.project.domain.Role;
import com.expense.project.domain.User;
import com.expense.project.dto.AuthRequest;
import com.expense.project.dto.AuthResponse;
import com.expense.project.dto.RegisterRequest;
import com.expense.project.dto.UserDto;
import com.expense.project.service.AuthService;

import jakarta.validation.Valid;

@RestController @RequestMapping("/api/auth")
public class AuthController {
  private final AuthService svc;
  public AuthController(AuthService svc){ this.svc = svc; }

  @PostMapping("/register")
  public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterRequest req){
    User u = svc.register(req);
    String role = u.getRoles().stream().map(Role::getName).findFirst().orElse("USER");
    return ResponseEntity.status(HttpStatus.CREATED)
      .body(new UserDto(u.getId(), u.getEmail(), u.getName(), role));
  }

 @PostMapping(value="/login", consumes="application/json", produces="application/json")
  public AuthResponse login(@Valid @RequestBody AuthRequest req) {
    return svc.login(req);
  }
}
