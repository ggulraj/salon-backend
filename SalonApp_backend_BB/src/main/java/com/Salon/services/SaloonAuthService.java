package com.Salon.services;

import com.Salon.dto.LoginRequest;
import com.Salon.dto.LoginResponse;
import com.Salon.dto.SaloonProfileResponse;
import com.Salon.dto.SaloonRegisterRequest;
import com.Salon.dto.Saloon_Response;
import com.Salon.dto.StaffRegisterRequest;

public interface SaloonAuthService 

{
    LoginResponse login_Saloon(LoginRequest request);
    
    void logout_Saloon();
    
    public Saloon_Response getSaloonProfile();
    
    

}
