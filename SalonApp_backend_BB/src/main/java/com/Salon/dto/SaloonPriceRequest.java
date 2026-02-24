package com.Salon.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SaloonPriceRequest 
{

	@NotBlank(message="Can not be Blank")
	@NotNull(message="Can not be null")
    @Min(value = 0, message = "Hair price must be 0 or greater")
    private Long hairPrice;

	@NotBlank(message="Can not be Blank")
	@NotNull(message="Can not be null")
    @Min(value = 0, message = "Beard price must be 0 or greater")
    private Long beardPrice;

	@NotBlank(message="Can not be Blank")
	@NotNull(message="Can not be null")
    @Min(value = 0, message = "Massage price must be 0 or greater")
    private Long massagePrice;

	@NotBlank(message="Can not be Blank")
	@NotNull(message="Can not be null")
    @Min(value = 0, message = "Scrub price must be 0 or greater")
    private Long scrubPrice;

	@NotBlank(message="Can not be Blank")
	@NotNull(message="Can not be null")
    @Min(value = 0, message = "Hair colour price must be 0 or greater")
    private Long hairColourPrice;

	@NotBlank(message="Can not be Blank")
	@NotNull(message="Can not be null")
    @Min(value = 0, message = "Facial price must be 0 or greater")
    private Long facialPrice;
}
