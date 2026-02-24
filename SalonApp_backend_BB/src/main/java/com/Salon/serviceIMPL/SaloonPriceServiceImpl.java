package com.Salon.serviceIMPL;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.Salon.dto.SaloonPriceRequest;
import com.Salon.dto.SaloonPriceResponse;
import com.Salon.entity.Saloon;
import com.Salon.entity.SaloonPrice;
import com.Salon.exceptions.AlreadyExistsException;
import com.Salon.exceptions.NotFoundException;
import com.Salon.exceptions.ResourceNotFoundException;
import com.Salon.repository.SaloonPriceRepository;
import com.Salon.repository.SaloonRepository;
import com.Salon.services.SaloonPriceService;

@Service
@RequiredArgsConstructor
public class SaloonPriceServiceImpl implements SaloonPriceService {

    private final SaloonPriceRepository priceRepository;
    private final SaloonRepository saloonRepository;


    @Override
    public SaloonPriceResponse savePrice(SaloonPriceRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Saloon saloon = saloonRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Saloon not found"));

        if (priceRepository.findBySaloon(saloon).isPresent()) {
            throw new AlreadyExistsException(
                    "Price already exists. Please update instead");
        }

        SaloonPrice price = SaloonPrice.builder()
                .saloon(saloon)
                .hairPrice(request.getHairPrice())
                .beardPrice(request.getBeardPrice())
                .massagePrice(request.getMassagePrice())
                .scrubPrice(request.getScrubPrice())
                .hairColourPrice(request.getHairColourPrice())
                .facialPrice(request.getFacialPrice())
                .build();

        priceRepository.save(price);
        return mapToResponse(price);
    }


    @Override
    public SaloonPriceResponse updatePrice(SaloonPriceRequest request) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Saloon saloon = saloonRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Saloon not found"));

        SaloonPrice price = priceRepository.findBySaloon(saloon)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Price not found"));

        // 🔥 PATCH behaviour
        if (request.getHairPrice() != null)
            price.setHairPrice(request.getHairPrice());

        if (request.getBeardPrice() != null)
            price.setBeardPrice(request.getBeardPrice());

        if (request.getMassagePrice() != null)
            price.setMassagePrice(request.getMassagePrice());

        if (request.getScrubPrice() != null)
            price.setScrubPrice(request.getScrubPrice());

        if (request.getHairColourPrice() != null)
            price.setHairColourPrice(request.getHairColourPrice());

        if (request.getFacialPrice() != null)
            price.setFacialPrice(request.getFacialPrice());

        priceRepository.save(price);
        return mapToResponse(price);
    }


    @Override
    public SaloonPriceResponse getMyPrice() 
    {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Saloon saloon = saloonRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Saloon not found"));

        SaloonPrice price = priceRepository.findBySaloon(saloon)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Price not added yet"));

        return mapToResponse(price);
    }


    private SaloonPriceResponse mapToResponse(SaloonPrice price) {

        return SaloonPriceResponse.builder()
                .hairPrice(price.getHairPrice())
                .beardPrice(price.getBeardPrice())
                .massagePrice(price.getMassagePrice())
                .scrubPrice(price.getScrubPrice())
                .hairColourPrice(price.getHairColourPrice())
                .facialPrice(price.getFacialPrice())
                .build();
    }
}
