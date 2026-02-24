package com.Salon.repository;

import com.Salon.entity.Saloon;
import com.Salon.entity.SaloonStaff;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SaloonStaffRepository
        extends JpaRepository<SaloonStaff, Long> 
{

	    Optional<SaloonStaff> findByName(String name);

	    List<SaloonStaff> findBySaloon(Saloon saloon);
	    
	    Optional<SaloonStaff> findByStaffCode(String staffCode);
	    
	    Page<SaloonStaff> findByIsActive(Boolean isActive, Pageable pageable);

	    boolean existsByEmailOrNumber(String email, String number);
	    
	    @Query("SELECT MAX(s.staffCode) FROM SaloonStaff s WHERE s.saloon = :saloon")
	    String countSaloonStaff(@Param("saloon") Saloon saloon);



	
}
