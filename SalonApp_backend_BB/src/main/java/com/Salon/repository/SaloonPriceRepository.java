package com.Salon.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.Salon.entity.Saloon;
import com.Salon.entity.SaloonPrice;

public interface SaloonPriceRepository extends JpaRepository<SaloonPrice, Long>
{
	Optional<SaloonPrice> findBySaloon(Saloon saloonId);

    boolean existsBySaloon(Saloon saloon);
	
    
}
