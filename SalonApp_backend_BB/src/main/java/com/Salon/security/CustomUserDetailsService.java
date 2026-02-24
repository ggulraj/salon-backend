package com.Salon.security;

import com.Salon.entity.User;
import com.Salon.repository.SaloonRepository;
import com.Salon.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final SaloonRepository saloonRepository;

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        //  User
        return userRepository.findByEmail(email)
                .map(user -> UserAuth.builder()
                        .email(user.getEmail())
                        .password(user.getPassword())
                        .role("ROLE_USER")
                        .build()
                )

                //Saloon
                .orElseGet(() ->
                        saloonRepository.findByEmail(email)
                                .map(saloon -> UserAuth.builder()
                                        .email(saloon.getEmail())
                                        .password(saloon.getPassword())
                                        .role("ROLE_SALOON")
                                        .build()
                                )
                                .orElseThrow(() ->
                                        new UsernameNotFoundException("Saloon not found")
                                )
                );
    }
}
