// ============================================
// 4. AuthService.java - Authentication Service
// ============================================
package com.polstat.himadastis.auth;

import com.polstat.himadastis.dto.LoginRequestDto;
import com.polstat.himadastis.dto.LoginResponseDto;
import com.polstat.himadastis.dto.RegisterRequestDto;
import com.polstat.himadastis.dto.UserDto;
import com.polstat.himadastis.entity.User;
import com.polstat.himadastis.mapper.UserMapper;
import com.polstat.himadastis.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public UserDto register(RegisterRequestDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email sudah terdaftar");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(request.getRole())
                .build();

        User savedUser = userRepository.save(user);
        return UserMapper.toDto(savedUser);
    }

    public LoginResponseDto login(LoginRequestDto request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );

            String accessToken = jwtUtil.generateAccessToken(authentication);

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

            return LoginResponseDto.builder()
                    .accessToken(accessToken)
                    .userId(user.getId())
                    .email(user.getEmail())
                    .name(user.getName())
                    .role(user.getRole())
                    .build();

        } catch (BadCredentialsException ex) {
            throw new RuntimeException("Email atau password salah");
        }
    }
}