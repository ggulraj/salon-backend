package com.Salon.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.Salon.common_response.ApiResponse;
import com.Salon.dto.*;
import com.Salon.entity.User;
import com.Salon.services.UserAuthService;
import com.Salon.services.LogoutService;
import com.Salon.services.OtpService;
import com.Salon.services.PasswordService;
import com.Salon.services.UserService;

@RestController
@RequestMapping("/api/user-auth")
//@PreAuthorize("hasRole('USER')")

public class UserAuthController {

	@Autowired
    private UserAuthService authService;
	@Autowired
    private UserService userService;
	@Autowired
    private LogoutService logoutService;
	@Autowired
    private OtpService otpService;

	
	 @PostMapping("/login")
	    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) 
	 	{
	        return ResponseEntity.ok(authService.loginUser(req));
	    }

	 @PatchMapping("/update")
		public ResponseEntity<ApiResponse<User>> updateProfile( @Valid @RequestBody UpdateUserRequest request)
		{
			System.out.println(request);
		    User updated = userService.updateUser(request);

		    return ResponseEntity.ok(
		        new ApiResponse<>(true, "Profile updated successfully", updated) );
		}

	 @GetMapping("/profile")
		public ResponseEntity<ApiResponse<User_Response>> getProfile() {

		  User_Response profile = authService.getProfile();

		    return ResponseEntity.ok(
		        ApiResponse.success("Profile fetched successfully", profile)
		    );
		}
	 
	  @PostMapping("/logout")
	    public ApiResponse<String> logout(HttpServletRequest request) {

	        String authHeader = request.getHeader("Authorization");
	        logoutService.logout(authHeader);

	        return ApiResponse.<String>builder()
	                .success(true)
	                .message("Logout successful")
	                .data("User logged out successfully")
	                .build();
	    }
	  
	  
	  
	 
    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse> sendOtp(@Valid @RequestBody OtpRequest request) 
    {
        otpService.sendOtp(request);
        return ResponseEntity.ok(new ApiResponse(true, "OTP sent successfully", null));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse> verifyOtp(@Valid @RequestBody VerifyOtpRequest request) 
    {
        otpService.verifyOtp(request);
        return ResponseEntity.ok(new ApiResponse(true, "OTP verified successfully", null));
    }
    
  


    

}

