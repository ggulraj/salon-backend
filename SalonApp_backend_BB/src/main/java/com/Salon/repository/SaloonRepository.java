package com.Salon.repository;

import com.Salon.entity.Saloon;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface SaloonRepository extends JpaRepository<Saloon, Long> {

    Optional<Saloon> findByEmail(String email);

    boolean existsByEmail(String email);
    List<Saloon> findByNameContainingIgnoreCase(String keyword);

    @Query("""
    	    SELECT s FROM Saloon s
    	    WHERE (:name IS NULL OR LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%')))
    	    AND (:city IS NULL OR LOWER(s.city) LIKE LOWER(CONCAT('%', :city, '%')))
    	    AND (:status IS NULL OR s.active = :status)
    	""")
    	List<Saloon> searchSaloon(
    	    @Param("name") String name,
    	    @Param("city") String city,
    	    @Param("status") Boolean status
    	);

}
