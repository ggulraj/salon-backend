package com.Salon.controller;

import jakarta.servlet.http.HttpServlSalon
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.Salon.common_response.ApiResponse;
import com.Salon.dto.LoginRequest;
import com.Salon.dto.LoginResponse;
import com.Salon.dto.SaloonPriceRequest;
import com.Salon.dto.SaloonPriceResponse;
import com.Salon.dto.SaloonProfileResponse;
import com.Salon.dto.SaloonRegisterRequest;
import com.Salon.dto.Saloon_Response;
import com.Salon.dto.StaffRegisterRequest;
import com.Salon.dto.StaffResponse;
import com.Salon.dto.UpdateSaloonRequest;
import com.Salon.dto.UpdateSaloonStaff;
import com.Salon.dto.UpdateUserRequest;
import com.Salon.entity.Saloon;
import com.Salon.entity.User;
import com.Salon.services.LogoutService;
import com.Salon.services.SaloonAuthService;
import com.Salon.services.SaloonPriceService;
import com.Salon.services.SaloonService;
import com.Salon.services.StaffService;

@RestController
@RequestMapping("/api/saloon-auth")
@RequiredArgsConstructor
//@PreAuthorize("hasRole('SALOON')")
public class SaloonAuthController {

    private final SaloonPriceService saloonPriceService;
    private final SaloonAuthService saloonAuthService;
    private final SaloonService saloonService;
    private final LogoutService logoutService;
    private final StaffService staffService;
    private final SaloonPriceService priceService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req) 
 	{
        return ResponseEntity.ok(saloonAuthService.login_Saloon(req));
    }

 @PatchMapping("/update")
	public ResponseEntity<ApiResponse<Saloon>> updateSaloonProfile( @Valid @RequestBody UpdateSaloonRequest request)
	{
	    Saloon updated = saloonService.updateSaloon(request);

	    return ResponseEntity.ok(
	        new ApiResponse<>(true, "Profile updated successfully", updated) );
	}

 @GetMapping("/profile")
	public ResponseEntity<ApiResponse<Saloon_Response>> getSaloonProfile() {

	 Saloon_Response saloonProfile = saloonAuthService.getSaloonProfile();

	    return ResponseEntity.ok(
	        ApiResponse.success("Profile fetched successfully", saloonProfile)
	    );
	}
 
  @PostMapping("/logout")
    public ApiResponse<String> logoutSaloon(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        logoutService.logout(authHeader);

        return ApiResponse.<String>builder()
                .success(true)
                .message("Logout successful")
                .data("User logged out successfully")
                .build();
    }
  
  /*Create Staff */

  @PostMapping("/create-staff")
  public ResponseEntity<StaffResponse> createStaff(@Valid @RequestBody StaffRegisterRequest request) 
  {

      StaffResponse response = staffService.createStaff(request);
      return new ResponseEntity<>(response, HttpStatus.CREATED);
  }

  /* Update Staff*/

  @PatchMapping("/update-staff/{id}")
  public ResponseEntity<StaffResponse> updateStaff(@PathVariable("id") Long id,
		  										   @Valid @RequestBody UpdateSaloonStaff request) 
  {

      StaffResponse response = staffService.updateStaff(id, request);
      return ResponseEntity.ok(response);
  }

  /*FIndById*/

  @GetMapping("/staff/{id}")
  public ResponseEntity<StaffResponse> findById(@PathVariable Long id) 
  {
      return ResponseEntity.ok(staffService.findById(id));
  }

  /*FindLAll /ACTIVE/INACTIVE*/

  @GetMapping("staff/findAll")
  public ResponseEntity<List<StaffResponse>> findAllStaff(@RequestParam(required = false) Boolean isActive,
          												  @RequestParam(defaultValue = "0") int page,
          												  @RequestParam(defaultValue = "10") int size,
          												  @RequestParam(defaultValue = "id") String sortBy,
          												  @RequestParam(defaultValue = "asc") String sortDir) 
  {
      List<StaffResponse> list = staffService.findAll(isActive, page, size, sortBy, sortDir);
      return ResponseEntity.ok(list);
  }

  /*Delete Staff*/

  @DeleteMapping("/delete-staff/{id}")
  public ResponseEntity<String> deleteStaff(@PathVariable Long id)
  {
      staffService.deleteStaff(id);
      return ResponseEntity.ok("Staff deactivated successfully");
  }
  
  
  
  @PostMapping("/add-price")
  public ResponseEntity<SaloonPriceResponse> savePrice(
          @Valid @RequestBody SaloonPriceRequest request) {

      return ResponseEntity.ok(priceService.savePrice(request));
  }

  /*PATCH UPDATE*/
  @PatchMapping("/update-price")
  public ResponseEntity<SaloonPriceResponse> updatePrice(
          @RequestBody SaloonPriceRequest request) {

      return ResponseEntity.ok(priceService.updatePrice(request));
  }

  /*GET Price*/
  @GetMapping("/get-price")
  public ResponseEntity<SaloonPriceResponse> getMyPrice() {

      return ResponseEntity.ok(priceService.getMyPrice());
  }
  
  
}
