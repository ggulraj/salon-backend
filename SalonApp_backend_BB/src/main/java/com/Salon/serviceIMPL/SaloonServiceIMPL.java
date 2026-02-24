package com.Salon.serviceIMPL;

import com.Salon.dto.SaloonRegisterRequest;
import com.Salon.dto.UpdateSaloonRequest;
import com.Salon.dto.UpdateUserRequest;
import com.Salon.entity.Saloon;
import com.Salon.entity.User;
import com.Salon.exceptions.AlreadyExistsException;
import com.Salon.exceptions.InvalidCredentialsException;
import com.Salon.exceptions.NotFoundException;
import com.Salon.repository.SaloonRepository;
import com.Salon.services.SaloonService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SaloonServiceIMPL implements SaloonService {

    private final SaloonRepository saloonRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Saloon registerSaloon(SaloonRegisterRequest request) 
    {

    	System.out.println(request);
    	
        if (saloonRepository.existsByEmail(request.getEmail()))
        {
            throw new AlreadyExistsException("Saloon already registered with this email");
        }

        Saloon saloon = Saloon.builder()
                .name(request.getName())
                .email(request.getEmail())
                .number(request.getNumber())
                .address(request.getAddress())
                .city(request.getCity())
                .password(passwordEncoder.encode(request.getPassword()))
                .active(true)
                .build();

        return saloonRepository.save(saloon);
    }

    @Override
    public Saloon updateSaloon(UpdateSaloonRequest req) 
    {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        Saloon saloon = saloonRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (req.getName() != null) {
        	saloon.setName(req.getName());
        }

        if (req.getNumber() != null) {
        	saloon.setNumber(req.getNumber());
        }

        if (req.getNewPassword() != null) {

            if (!passwordEncoder.matches(
                    req.getOldPassword(), saloon.getPassword())) {
                throw new InvalidCredentialsException("Old password incorrect");
            }

            saloon.setPassword(passwordEncoder.encode(req.getNewPassword()));
        }

        return saloonRepository.save(saloon);
    }



    @Override
    public Saloon getSaloonByEmail(String email) 
    {
        return saloonRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    @Override
    public Saloon findBySaloonId(Long saloonId) {

        return saloonRepository.findById(saloonId)
                .orElseThrow(() -> new NotFoundException("Saloon not found"));
    }

    public List<Saloon> searchSaloon(String keyword) {
        return saloonRepository.findByNameContainingIgnoreCase(keyword);
    }

	@Override
	public List<Saloon> filterByPrice(Double minPrice, Double maxPrice) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Saloon> searchSaloon(String name, String city, Boolean status) 
	{
	    return saloonRepository.searchSaloon(name, city, status);
	}

    
    
}
