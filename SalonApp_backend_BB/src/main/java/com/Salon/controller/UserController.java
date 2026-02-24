package com.Salon.controller;

import lombok.RequiredArgsConstructor;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.Salon.common_response.ApiResponse;
import com.Salon.dto.CreateUserRequest;
import com.Salon.dto.UpdateUserRequest;
import com.Salon.entity.User;
import com.Salon.services.UserAuthService;
import com.Salon.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
    private UserService userService;
	
	
	@PostMapping("/create")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody CreateUserRequest request) 
	{
        User user = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse(true, "User created successfully", user));
    }

	

}
