package com.Salon.serviceIMPL;

import lombok.RequiredArgsConstructor;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Salon.dto.CreateUserRequest;
import com.Salon.dto.UpdateUserRequest;
import com.Salon.entity.User;
import com.Salon.exceptions.AlreadyExistsException;
import com.Salon.exceptions.FileUploadException;
import com.Salon.exceptions.InvalidCredentialsException;
import com.Salon.exceptions.NotFoundException;
import com.Salon.exceptions.UnauthorizedException;
import com.Salon.repository.UserRepository;
import com.Salon.services.UserService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User createUser(CreateUserRequest request) {

    	
        if (userRepository.findByEmail(request.getEmail()).isPresent())
        {
            throw new AlreadyExistsException("User already exists");
        }
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .number(request.getNumber())
                .build();

        return userRepository.save(user);
    }

    @Override
    public User updateUser(UpdateUserRequest req) {

    	System.out.println("IMPL = "+req);
    	
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (req.getName() != null) {
            user.setName(req.getName());
        }

        if (req.getNumber() != null) {
            user.setNumber(req.getNumber());
        }

        if (req.getNewPassword() != null) {

            if (!passwordEncoder.matches(
                    req.getOldPassword(), user.getPassword())) {
                throw new InvalidCredentialsException("Old password incorrect");
            }

            user.setPassword(passwordEncoder.encode(req.getNewPassword()));
        }

        return userRepository.save(user);
    }



    @Override
    public User getUserByEmail(String email) 
    {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

}
