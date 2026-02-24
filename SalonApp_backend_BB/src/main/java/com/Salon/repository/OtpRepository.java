package com.Salon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import com.Salon.entity.OTP;

import java.util.Optional;

@Repository
public interface OtpRepository extends JpaRepository<OTP,Long> {
    Optional<OTP> findByEmail(String email);

    Optional<OTP> findTopByEmailOrderByCreatedAtDesc(String email);

    void deleteByEmail(String email);
}
