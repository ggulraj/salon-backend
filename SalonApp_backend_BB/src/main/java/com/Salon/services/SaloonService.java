package com.Salon.services;

import java.util.List;


import com.Salon.dto.SaloonRegisterRequest;
import com.Salon.dto.UpdateSaloonRequest;
import com.Salon.dto.UpdateUserRequest;
import com.Salon.entity.Saloon;
import com.Salon.entity.User;

public interface SaloonService {

    public Saloon registerSaloon(SaloonRegisterRequest request);

    public Saloon updateSaloon(UpdateSaloonRequest u);
    
	public Saloon getSaloonByEmail(String email);
	 
    Saloon findBySaloonId(Long saloonId);
    
    List<Saloon> filterByPrice(Double minPrice, Double maxPrice);
   
	List<Saloon> searchSaloon(String name, String city, Boolean status);
    
	

//    searchSaloon();
}
