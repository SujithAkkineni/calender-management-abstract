package com.scheduler.service;

import com.scheduler.dto.AuthResponseDTO;
import com.scheduler.dto.LoginRequestDTO;
import com.scheduler.dto.SignupRequestDTO;
import com.scheduler.entity.User;
import com.scheduler.exception.UnauthorizedException;
import com.scheduler.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private AuthenticationManager authenticationManager;

    public AuthResponseDTO login(LoginRequestDTO loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            User user = userService.getUserByUsername(loginRequest.getUsername());

            if (!userService.validatePassword(user, loginRequest.getPassword())) {
                throw new UnauthorizedException("Invalid username or password");
            }

            String token = jwtTokenProvider.generateToken(authentication);

            return new AuthResponseDTO(token, userService.convertToDTO(user));
        } catch (Exception ex) {
            throw new UnauthorizedException("Invalid username or password");
        }
    }

    public AuthResponseDTO signup(SignupRequestDTO signupRequest) {
        userService.registerUser(signupRequest);
        User user = userService.getUserByUsername(signupRequest.getUsername());
        String token = jwtTokenProvider.generateToken(user.getUsername());

        return new AuthResponseDTO(token, userService.convertToDTO(user));
    }

    public String refreshToken(String username) {
        return jwtTokenProvider.generateToken(username);
    }
}
