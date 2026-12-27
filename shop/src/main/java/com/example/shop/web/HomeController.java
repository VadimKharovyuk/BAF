package com.example.shop.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

// Страницы для покупателя в браузере. Возвращает не JSON, а имя HTML-шаблона
@Controller
public class HomeController {

    // Домашняя страница: шаблон templates/home.html
    @GetMapping("/")
    public String home() {
        return "home";
    }
}
