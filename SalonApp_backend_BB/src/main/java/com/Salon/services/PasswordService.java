package com.Salon.services;

public interface PasswordService {
    void resetPassword(String email, String newPassword, String confirmPassword);
}
