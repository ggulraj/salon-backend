package com.Salon.services;

import com.Salon.dto.OtpRequest;
import com.Salon.dto.VerifyOtpRequest;

public interface OtpService

{
	void sendOtp(OtpRequest request);
	void verifyOtp(VerifyOtpRequest request);
}

