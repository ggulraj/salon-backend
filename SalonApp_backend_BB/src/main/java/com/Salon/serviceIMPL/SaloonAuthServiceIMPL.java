package com.Salon.serviceIMPL;

import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.Salon.controller.UserAuthController;
import com.Salon.dto.CreateUserRequest;
import com.Salon.dto.LoginRequest;
import com.Salon.dto.LoginResponse;
import com.Salon.dto.SaloonProfileResponse;
import com.Salon.dto.SaloonRegisterRequest;
import com.Salon.dto.Saloon_Response;
import com.Salon.entity.BlacklistedToken;
import com.Salon.entity.Saloon;
import com.Salon.entity.User;
import com.Salon.exceptions.NotFoundException;
import com.Salon.exceptions.UnauthorizedException;
import com.Salon.repository.BlacklistedTokenRepository;
import com.Salon.repository.SaloonRepository;
import com.Salon.repository.UserRepository;
import com.Salon.security.JwtUtils;
import com.Salon.services.SaloonAuthService;
import com.Salon.services.UserAuthService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class SaloonAuthServiceIMPL implements SaloonAuthService
{

    private final SaloonRepository saloonRepository;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final BlacklistedTokenRepository blacklistedTokenRepository;
    
    @Override
    public LoginResponse login_Saloon(LoginRequest request) 
    {
    	System.out.println("IMPL = "+request);
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );

        return LoginResponse.builder()
                .token(jwtUtils.generateToken(request.getEmail(),"ROLE_SALOON"))
                .expirationTime("2 Hour")
                .build();
    }

    
    
   

    @Override
    public void logout_Saloon() {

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
    public Saloon_Response getSaloonProfile() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Saloon saloon = saloonRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));

        //Entity → DTO
        Saloon_Response response = new Saloon_Response();
        response.setName(saloon.getName());
        response.setEmail(saloon.getEmail());
        response.setNumber(saloon.getNumber());
        response.setAddress(saloon.getAddress());
        response.setCity(saloon.getCity());
        
        return response;
    }


}