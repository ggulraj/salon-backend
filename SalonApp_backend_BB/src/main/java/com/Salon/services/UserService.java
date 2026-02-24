package com.Salon.services;


import org.springframework.web.multipart.MultipartFile;


import com.Salon.dto.CreateUserRequest;
import com.Salon.dto.UpdateUserRequest;
import com.Salon.entity.User;

import jakarta.validation.Valid;

public interface UserService 
{

    public User createUser(CreateUserRequest request);

    public User updateUser(UpdateUserRequest u);
    
   	public User getUserByEmail(String email);

   	
   	
//    public void createUser(User user , String authHeader);

    
//    public User updateUser(User u ,Long id, String authHeader);
    
   

}
