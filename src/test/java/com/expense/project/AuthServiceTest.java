package com.expense.project;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.expense.project.domain.Role;
import com.expense.project.domain.User;
import com.expense.project.dto.RegisterRequest;
import com.expense.project.repo.RoleRepository;
import com.expense.project.repo.UserRepository;
import com.expense.project.security.JwtUtil;
import com.expense.project.service.AuthService;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    AuthenticationManager am;
    @Mock
    UserRepository users;
    @Mock
    RoleRepository roles;
    @Mock
    PasswordEncoder enc;
    @Mock
    JwtUtil jwt;

    @InjectMocks
    AuthService svc;

    @Test
    void register_new_email_creates_user() {
        when(users.findByEmail("x@y.com")).thenReturn(Optional.empty());
        Role r = new Role();
        r.setId(1L);
        r.setName("USER");
        when(roles.findByName("USER")).thenReturn(Optional.of(r));
        when(enc.encode("123")).thenReturn("ENC");

        User u = svc.register(new RegisterRequest("x@y.com", "X", "123", null));

        assertEquals("x@y.com", u.getEmail());
        assertEquals("ENC", u.getPassword());
        assertTrue(u.getRoles().stream().anyMatch(ro -> ro.getName().equals("USER")));
    }
}
