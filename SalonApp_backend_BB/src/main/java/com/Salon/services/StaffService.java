package com.Salon.services;

import java.util.List;


import com.Salon.dto.StaffRegisterRequest;
import com.Salon.dto.StaffResponse;
import com.Salon.dto.UpdateSaloonStaff;

public interface StaffService 
{


	List<StaffResponse> staff_isActive(Boolean status);

    List<StaffResponse> staff_isNotActive(Boolean status);

    List<StaffResponse> findAll(Boolean isActive);

    StaffResponse findById(Long id);

    StaffResponse createStaff(StaffRegisterRequest request);

    StaffResponse updateStaff(Long id, UpdateSaloonStaff request);

    void deleteStaff(Long id);
    
    public List<StaffResponse> findAll( Boolean isActive, int page,int size,String sortBy, String sortDir);
	

}
