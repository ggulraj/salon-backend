package com.Salon.serviceIMPL;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Salon.entity.User;
import com.Salon.repository.OtpRepository;
import com.Salon.repository.UserRepository;
import com.Salon.services.PasswordService;

@Service
@RequiredArgsConstructor
public class PasswordServiceImpl implements PasswordService {

    private final UserRepository userRepository ;
    private final OtpRepository otpRepository ;
    private final PasswordEncoder passwordEncoder ;

    @Override
    public void resetPassword(String email, String newPassword, String confirmPassword) {

        if(!newPassword.equals(confirmPassword)){
            throw new RuntimeException("Passwords do not match");
        }

        if(otpRepository.findTopByEmailOrderByCreatedAtDesc(email).isPresent()){
            throw new RuntimeException("OTP verification required");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

    }
}
