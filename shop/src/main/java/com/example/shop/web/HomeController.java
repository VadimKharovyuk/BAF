package com.example.shop.web;

import com.example.shop.service.CatalogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Страницы для покупателя в браузере. Возвращает не JSON, а имя HTML-шаблона
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CatalogService catalogService;

    // Домашняя страница с каталогом: шаблон templates/home.html.
    // Всё, что положено в model, доступно в шаблоне
    @GetMapping("/")
    public String home(@RequestParam(required = false) String search,
                       @RequestParam(defaultValue = "0") int page,
                       Model model) {
        model.addAttribute("products", catalogService.findProducts(search, page));
        model.addAttribute("search", search);
        return "home";
    }
}
