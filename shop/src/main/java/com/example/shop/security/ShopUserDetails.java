package com.example.shop.security;

import com.example.shop.user.AppUser;
import lombok.Getter;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.List;

// Вошедший пользователь, хранится в сессии. Только то, что нужно на каждой странице, без сущности
@Getter
public class ShopUserDetails extends User {

    private final Long userId;
    private final String fullName;

    public ShopUserDetails(AppUser user) {
        super(user.getEmail(), user.getPasswordHash(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())));
        this.userId = user.getId();
        this.fullName = user.getFullName();
    }
}
