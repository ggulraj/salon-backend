package com.Salon.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Saloon_Response 
{
	private String name;
    private String email;
    private String number;
    private String address;
    private String city;

}
