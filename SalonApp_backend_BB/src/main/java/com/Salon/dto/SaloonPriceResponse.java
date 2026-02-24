package com.Salon.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SaloonPriceResponse 
{

    private Long hairPrice;
    private Long beardPrice;
    private Long massagePrice;
    private Long scrubPrice;
    private Long hairColourPrice;
    private Long facialPrice;

}
