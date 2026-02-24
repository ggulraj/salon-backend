package com.Salon.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UpdateUserRequest 
{

    private String name;

    @Pattern( regexp = "^[6-9][0-9]{9}$", message = "Phone number must be start with 6,7,8,9" )
    private String number;
    
    private String oldPassword;
    
    @Size(min = 6,message ="Password size minimum 6")
    private String newPassword;
    

}
