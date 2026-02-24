package com.Salon.services;
import com.Salon.dto.CreateUserRequest;
import com.Salon.dto.LoginRequest;
import com.Salon.dto.LoginResponse;
import com.Salon.dto.User_Response;

import jakarta.validation.Valid;

import com.Salon.dto.LoginResponse;

public interface UserAuthService 

{
    LoginResponse loginUser(LoginRequest request);
    
    void logout();
    
    public User_Response getProfile();
    
    

}
