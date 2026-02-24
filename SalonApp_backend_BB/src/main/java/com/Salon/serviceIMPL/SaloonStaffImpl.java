package com.Salon.serviceIMPL;

import com.Salon.dto.StaffRegisterRequest;
import com.Salon.dto.StaffResponse;
import com.Salon.dto.UpdateSaloonStaff;
import com.Salon.entity.Saloon;
import com.Salon.entity.SaloonStaff;
import com.Salon.exceptions.AlreadyExistsException;
import com.Salon.exceptions.InvalidCredentialsException;
import com.Salon.exceptions.NotFoundException;
import com.Salon.exceptions.ResourceNotFoundException;
import com.Salon.repository.SaloonRepository;
import com.Salon.repository.SaloonStaffRepository;
import com.Salon.services.StaffService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.apache.coyote.BadRequestException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;


@Service
@RequiredArgsConstructor
public class SaloonStaffImpl implements StaffService {

    private final SaloonStaffRepository staffRepository;
    private final SaloonRepository saloonRepository;


    @Override
    public StaffResponse createStaff(StaffRegisterRequest request) {

        String saloonEmail = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName(); 

        Saloon saloon = saloonRepository.findByEmail(saloonEmail)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Saloon not found for email = " + saloonEmail));

        if (staffRepository.existsByEmailOrNumber(
                request.getEmail(), request.getNumber())) {

            throw new AlreadyExistsException(
                    "Staff already exists with given email or number");
        }

        String staffCode = generateStaffCode(saloon);

        SaloonStaff staff = SaloonStaff.builder()
                .staffCode(staffCode)
                .name(request.getName())
                .email(request.getEmail())
                .number(request.getNumber())
                .salary(request.getSalary())
                .address(request.getAddress())
                .city(request.getCity())
                .saloon(saloon)     // 🔥 JWT se aaya
                .isActive(true)
                .build();

        staffRepository.save(staff);
        return mapToResponse(staff);
    }



    @Override
    public StaffResponse updateStaff(Long id, UpdateSaloonStaff request) {

        SaloonStaff staff = staffRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Staff does not exist with id = " + id));

        if (request.getName() != null)
            staff.setName(request.getName());

        if (request.getNumber() != null)
            staff.setNumber(request.getNumber());

        if (request.getSalary() != null)
            staff.setSalary(request.getSalary());

        if (request.getAddress() != null)
            staff.setAddress(request.getAddress());

        if (request.getCity() != null)
            staff.setCity(request.getCity());
        if (request.getIsActive() != null) {
            staff.setIsActive(request.getIsActive());
        }

        staffRepository.save(staff);
        return mapToResponse(staff);
    }


    @Override
    public StaffResponse findById(Long id) {

        SaloonStaff staff = staffRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id = " + id));

        return mapToResponse(staff);
    }


    
    public List<StaffResponse> findAll( Boolean isActive, int page,int size,String sortBy, String sortDir)
    {

        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<SaloonStaff> pageResult; 
        	

        if (isActive == null) {
            pageResult = staffRepository.findAll(pageable);
        } else {
            pageResult = staffRepository.findByIsActive(isActive, pageable);
        }
        

        if (pageResult.isEmpty()) {
            throw new ResourceNotFoundException("No staff found");
        }

        return pageResult.getContent()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    


//    @Override
//    public List<StaffResponse> staff_isActive(Boolean status) {
//
//        List<SaloonStaff> staffList = staffRepository.findByIsActive(status);
//
//        if (staffList.isEmpty()) {
//            throw new ResourceNotFoundException("No active staff found");
//        }
//
//        return staffList.stream().map(this::mapToResponse).toList();
//        		
//    }



//    @Override
//    public List<StaffResponse> staff_isNotActive(Boolean status) {
//
//        List<SaloonStaff> staffList = staffRepository.findByIsActive(status);
//        if (staffList.isEmpty())
//        {
//            throw new ResourceNotFoundException("No active staff found");
//        }
//        
//
//        return staffList.stream().map(this::mapToResponse).toList();
//    }


    @Override
    public void deleteStaff(Long id) {

        SaloonStaff staff = staffRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Staff not found with id = " + id));

        staff.setIsActive(false);
        staffRepository.save(staff);
    }

    
    
//    private String generateStaffCode(Saloon saloon)
//    {
//    	String countSaloonStaff = staffRepository.countSaloonStaff(saloon);
////        long count = staffRepository.countSaloonStaff(saloon);
//        
//        String next = countSaloonStaff + 1;
//
//        return String.format("STAFF%02d", next);
//    }
    
    private String generateStaffCode(Saloon saloon) {

        String lastStaffCode = staffRepository.countSaloonStaff(saloon);
        int nextNumber = 1;

        if (lastStaffCode != null) {
            String numberPart = lastStaffCode.replace("STAFF", "");
            nextNumber = Integer.parseInt(numberPart) + 1;
        }

        return String.format("STAFF%02d", nextNumber);
    }

    
    
    

    private StaffResponse mapToResponse(SaloonStaff staff) {

        return StaffResponse.builder()
//                .id(staff.getId())
                .name(staff.getName())
                .email(staff.getEmail())
                .number(staff.getNumber())
//                .salary(staff.getSalary())
                .address(staff.getAddress())
                .city(staff.getCity())
                .staffCode(staff.getStaffCode())
                .isActive(staff.getIsActive())
                .build();
    }


	@Override
	public List<StaffResponse> staff_isActive(Boolean status) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public List<StaffResponse> staff_isNotActive(Boolean status) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public List<StaffResponse> findAll(Boolean isActive) {
		// TODO Auto-generated method stub
		return null;
	}
    
    
    
    
}
