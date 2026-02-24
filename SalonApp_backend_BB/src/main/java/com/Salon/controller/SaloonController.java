package com.Salon.controller;

import com.Salon.common_response.ApiResponse;
import com.Salon.dto.SaloonRegisterRequest;
import com.Salon.dto.StaffRegisterRequest;
import com.Salon.dto.StaffResponse;
import com.Salon.entity.Saloon;
import com.Salon.entity.SaloonStaff;
import com.Salon.services.SaloonPriceService;
import com.Salon.services.SaloonService;
import com.Salon.services.StaffService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/saloon")
@RequiredArgsConstructor
public class SaloonController 
{

    private final SaloonService saloonService;
    private final StaffService staffService;
    private final SaloonPriceService saloonPriceService;
    
    @PostMapping("/create")
    public ApiResponse<Saloon> registerSaloon(@Valid @RequestBody SaloonRegisterRequest request) 
    {
        return ApiResponse.<Saloon>builder()
                .success(true)
                .message("Saloon registered successfully")
                .data(saloonService.registerSaloon(request))
                .build();
    }
    
    @GetMapping("/{saloonId}")
    public ApiResponse<Saloon> getById(@PathVariable("saloonId") Long saloonId) 
    {
    		System.out.println(saloonId);
        return ApiResponse.<Saloon>builder()
                .success(true)
                .message("Saloon fetched successfully")
                .data(saloonService.findBySaloonId(saloonId))
                .build();
    }
    
    
    
//    @GetMapping("/search")
//    public ResponseEntity<ApiResponse<List<Saloon>>> search(
//            @RequestParam String keyword) {
//
//        List<Saloon> result = saloonService.searchSaloon(keyword);
//
//        return ResponseEntity.ok(
//                new ApiResponse<>(true, "Saloon list fetched", result)
//        );
//    }

    @GetMapping("/search")
    public ResponseEntity<List<Saloon>> searchSaloon(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) Boolean status
    ) {
        return ResponseEntity.ok(
                saloonService.searchSaloon(name, city, status)
        );
    }
    
    @GetMapping("/filter-by-price")
    public ResponseEntity<ApiResponse<List<Saloon>>> filterByPrice(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice)
    {

        List<Saloon> result =
                saloonService.filterByPrice(minPrice, maxPrice);

        return ResponseEntity.ok(new ApiResponse<>(true, "Filtered saloons", result));
    
    } 
    
}
