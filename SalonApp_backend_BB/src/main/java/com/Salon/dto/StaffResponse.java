package com.Salon.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StaffResponse {

    private String staffCode;
    private String name;
    private String email;
    private String number;
    private String address;
    private String city;
    private Boolean isActive;
}
