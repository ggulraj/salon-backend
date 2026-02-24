package com.Salon.services;

import java.time.LocalDateTime;

import com.berrybloomer.entity.BlacklistedToken;

public interface LogoutService 
{

	public void logout(String authHeader) ;

    public boolean isTokenBlacklisted(String token);
}
