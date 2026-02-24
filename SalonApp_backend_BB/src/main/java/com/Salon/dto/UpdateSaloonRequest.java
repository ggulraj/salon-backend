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
public class UpdateSaloonRequest 
{

	@Size(min = 3,message ="name size minimum 3")
    private String name;

    @Pattern( regexp = "^[6-9][0-9]{9}$", message = "Phone number start with 6,7,8,9" )
    @Size(min = 10,max = 10,message = "Number should be minimum 10 digit")
    private String number;
    
    @Size(min = 3,message ="Adress size minimum 3")
    private String address;
    
    @Size(min = 3,message ="City size minimum 3")
    private String city;
    
    private String oldPassword;
    
    @Size(min = 5,message ="Password size minimum 6")
    private String newPassword;
    
    
    

}
    