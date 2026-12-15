
package com.medicare.hospital.service;

import com.medicare.hospital.dto.*;
import com.medicare.hospital.entity.*;
import com.medicare.hospital.repository.*;
import com.medicare.hospital.security.JwtService;

import java.util.HashSet;
import java.util.Set;

import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;
    private final AuthenticationManager auth;
    private final JwtService jwt;

    public AuthService(
            UserRepository u,
            RoleRepository r,
            PasswordEncoder e,
            AuthenticationManager a,
            JwtService j) {

        users = u;
        roles = r;
        encoder = e;
        auth = a;
        jwt = j;
    }

    // USER REGISTRATION
    @Transactional
    public AuthResponse register(RegisterRequest q) {

        if (users.existsByUsername(q.username())) {
            throw new IllegalArgumentException(
                    "Username already exists"
            );
        }

        if (users.existsByEmail(q.email())) {
            throw new IllegalArgumentException(
                    "Email already exists"
            );
        }

        // Public registration always assigns PATIENT
        Role patientRole = roles.findByRoleName(RoleName.PATIENT)
                .orElseGet(() -> {
                    Role role = new Role();
                    role.setRoleName(RoleName.PATIENT);
                    return roles.save(role);
                });

        User user = new User();

        user.setUsername(q.username());
        user.setEmail(q.email());

        user.setPasswordHash(
                encoder.encode(q.password())
        );

        user.setRoles(new HashSet<>(Set.of(patientRole)));

        users.save(user);

        String token = jwt.generate(user.getUsername());

        return new AuthResponse(
                token,
                "Bearer",
                user.getUsername(),
                RoleName.PATIENT,
                "Registration successful"
        );
    }

    // USER LOGIN WITH ROLE VERIFICATION
    public AuthResponse login(LoginRequest q) {

        // Verify username and password
        auth.authenticate(
                new UsernamePasswordAuthenticationToken(
                        q.username(),
                        q.password()
                )
        );

        // Fetch actual user from database
        User user = users.findByUsername(q.username())
                .orElseThrow(() ->
                        new BadCredentialsException("User not found")
                );

        // Check whether selected role belongs to this user
        boolean roleMatches = user.getRoles()
                .stream()
                .anyMatch(role ->
                        role.getRoleName() == q.role()
                );

        if (!roleMatches) {
            throw new BadCredentialsException(
                    "You are not registered with the selected role"
            );
        }

        // Generate JWT only after successful role verification
        String token = jwt.generate(user.getUsername());

        return new AuthResponse(
                token,
                "Bearer",
                user.getUsername(),
                q.role(),
                "Login successful"
        );
    }
}
