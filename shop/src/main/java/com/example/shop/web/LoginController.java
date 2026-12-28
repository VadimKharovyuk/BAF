package com.example.shop.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Страница входа. Саму отправку формы (POST /login) обрабатывает Spring Security
@Controller
public class LoginController {

    @GetMapping("/login")
    public String form() {
        return "login";
    }
}
