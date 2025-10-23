package com.chaozhang.security.common.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.chaozhang.security.common.entity.AuthenticationRequest;
import com.chaozhang.security.common.entity.AuthenticationResponse;
import com.chaozhang.security.common.entity.RegisterRequest;
import com.chaozhang.security.entity.Role;
import com.chaozhang.security.entity.User;
import com.chaozhang.security.entity.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
         var user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .lastname(request.getLastname())
                .firstname(request.getFirstname())
                .address(request.getAddress())
                .phone(request.getPhone())
                .enabled(request.isEnabled())
                .email(request.getEmail())
                .role(Role.USER)
                .build();
        userMapper.insert(user);
        String token = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(token)
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );
        var user = userMapper.selectOne(new QueryWrapper<User>().eq("username", request.getUsername()));
        String token = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(token)
                .build();
    }
}