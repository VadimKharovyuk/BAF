package com.example.shop.web;

import com.example.shop.dto.ProductPage;
import com.example.shop.security.ShopUserDetails;
import com.example.shop.service.CatalogService;
import com.example.shop.service.PriceVisibilityService;
import com.example.shop.service.ProductSearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Страницы для покупателя в браузере. Возвращает не JSON, а имя HTML-шаблона
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CatalogService catalogService;
    private final ProductSearchService searchService;
    private final PriceVisibilityService priceVisibility;

    // Домашняя страница с каталогом: шаблон templates/home.html.
    // Всё, что положено в model, доступно в шаблоне
    @GetMapping("/")
    public String home(@RequestParam(required = false) String search,
                       @RequestParam(defaultValue = "0") int page,
                       @AuthenticationPrincipal ShopUserDetails user,
                       Model model) {
        // без строки поиска показываем каталог, иначе ищем
        ProductPage productPage = search == null || search.isBlank()
                ? catalogService.findProducts(page)
                : searchService.search(search, page);
        model.addAttribute("productPage", priceVisibility.forViewer(productPage, user));
        model.addAttribute("pageNumbers", Pagination.numbers(productPage.page(), productPage.totalPages()));
        model.addAttribute("search", search);
        return "home";
    }
}
