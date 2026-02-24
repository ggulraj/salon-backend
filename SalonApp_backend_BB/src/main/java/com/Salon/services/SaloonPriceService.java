package com.Salon.services;

import com.Salon.dto.SaloonPriceRequest;
import com.Salon.dto.SaloonPriceResponse;
import com.Salon.entity.SaloonPrice;

public interface SaloonPriceService {

    SaloonPriceResponse savePrice(SaloonPriceRequest request);

    SaloonPriceResponse updatePrice(SaloonPriceRequest request);

    SaloonPriceResponse getMyPrice();
}
