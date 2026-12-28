package com.example.shop.security;

import com.example.shop.repository.AppUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

// Ищет пользователя по email при входе. Пароль с хешем сравнивает сам Spring Security
@Service
@RequiredArgsConstructor
public class ShopUserDetailsService implements UserDetailsService {

    private final AppUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) {
        // в базе email в нижнем регистре
        return userRepository.findByEmail(email.trim().toLowerCase(Locale.ROOT))
                .map(ShopUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("user not found"));
    }
}
