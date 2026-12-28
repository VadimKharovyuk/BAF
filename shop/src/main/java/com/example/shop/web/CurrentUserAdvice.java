package com.example.shop.web;

import com.example.shop.security.ShopUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

// Кладёт вошедшего пользователя в модель всех страниц, чтобы шапка показала его имя
@ControllerAdvice(basePackageClasses = CurrentUserAdvice.class)
public class CurrentUserAdvice {

    // у гостя будет null
    @ModelAttribute("currentUser")
    public ShopUserDetails currentUser(@AuthenticationPrincipal ShopUserDetails user) {
        return user;
    }
}
