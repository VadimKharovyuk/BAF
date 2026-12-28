package com.example.fakebaf.product;

import com.example.fakebaf.exchange.ProductExchangeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Страницы товаров: templates/products.html и product-form.html
@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ProductExchangeService exchangeService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page, Model model) {
        model.addAttribute("products", productService.list(q, page));
        model.addAttribute("q", q);
        return "products";
    }

    // Не ждать расписания
    @PostMapping("/send")
    public String send() {
        exchangeService.sendProducts();
        return "redirect:/products";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("form", new ProductForm());
        return "product-form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("form") ProductForm form, BindingResult errors,
                         RedirectAttributes redirect) {
        checkSku(form, errors, null);
        if (errors.hasErrors()) {
            return "product-form";
        }
        productService.create(form);
        return toList(form, redirect);
    }

    @GetMapping("/{externalId}")
    public String editForm(@PathVariable String externalId, Model model) {
        model.addAttribute("form", productService.formFor(externalId));
        model.addAttribute("externalId", externalId);
        return "product-form";
    }

    @PostMapping("/{externalId}")
    public String update(@PathVariable String externalId,
                         @Valid @ModelAttribute("form") ProductForm form, BindingResult errors,
                         Model model, RedirectAttributes redirect) {
        checkSku(form, errors, externalId);
        if (errors.hasErrors()) {
            model.addAttribute("externalId", externalId);
            return "product-form";
        }
        productService.update(externalId, form);
        return toList(form, redirect);
    }

    private void checkSku(ProductForm form, BindingResult errors, String externalId) {
        if (form.getSku() != null && productService.isSkuTaken(form.getSku(), externalId)) {
            errors.rejectValue("sku", "taken", "Такий артикул вже є");
        }
    }

    // после сохранения показываем этот товар и его статус отправки
    private String toList(ProductForm form, RedirectAttributes redirect) {
        redirect.addAttribute("q", form.getSku().trim());
        return "redirect:/products";
    }
}
