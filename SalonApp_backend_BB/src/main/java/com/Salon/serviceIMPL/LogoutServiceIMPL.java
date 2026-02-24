package com.Salon.serviceIMPL;


import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.Salon.entity.BlacklistedToken;
import com.Salon.repository.BlacklistedTokenRepository;
import com.Salon.services.LogoutService;

import java.time.LocalDateTime;

@Service
public class LogoutServiceIMPL implements LogoutService {

	@Autowired
    private BlacklistedTokenRepository blacklistedTokenRepository;

	@Override
	public void logout(String authHeader) {
	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        throw new RuntimeException("Invalid Authorization Header");
	    }

	    String token = authHeader.substring(7); // "Bearer " remove
	    BlacklistedToken blacklistedToken = BlacklistedToken.builder()
	            .blacklistedAt(LocalDateTime.now())
	            .token(token)
	            .build();
	    blacklistedTokenRepository.save(blacklistedToken);
	}


    @Override
    public boolean isTokenBlacklisted(String token) {
        return blacklistedTokenRepository.existsByToken(token);
    }
}
