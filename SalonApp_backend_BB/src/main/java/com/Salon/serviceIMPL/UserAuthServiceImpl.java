package com.Salon.serviceIMPL;

import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Salon.dto.LoginRequest;
import com.Salon.dto.LoginResponse;
import com.Salon.dto.User_Response;
import com.Salon.entity.BlacklistedToken;
import com.Salon.entity.User;
import com.Salon.exceptions.InvalidCredentialsException;
import com.Salon.exceptions.NotFoundException;
import com.Salon.repository.BlacklistedTokenRepository;
import com.Salon.repository.UserRepository;
import com.Salon.security.JwtUtils;
import com.Salon.services.UserAuthService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.Salon.exceptions.UnauthorizedException;
import com.Salon.entity.BlacklistedToken;
import com.Salon.repository.BlacklistedTokenRepository;


@RequiredArgsConstructor
@Service
public class UserAuthServiceImpl implements UserAuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final BlacklistedTokenRepository blacklistedTokenRepository;
    
    @Override
    public LoginResponse loginUser(LoginRequest request) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        return LoginResponse.builder()
                .token(jwtUtils.generateToken(request.getEmail(), "ROLE_USER"))
                .expirationTime("2 Hour")
                .build();
    }


    
    
   

    @Override
    public void logout() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null ||
            !(authentication.getCredentials() instanceof String)) {
            throw new UnauthorizedException("Invalid token");
        }

        String token = (String) authentication.getCredentials();

        blacklistedTokenRepository.save(
            BlacklistedToken.builder()
                .token(token)
                .build()
        );

        SecurityContextHolder.clearContext();
    }



    @Override
    public User_Response getProfile() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));

        //Entity → DTO
        User_Response response = new User_Response();
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setNumber(user.getNumber());
        // password intentionally NOT set

        return response;
    }


}