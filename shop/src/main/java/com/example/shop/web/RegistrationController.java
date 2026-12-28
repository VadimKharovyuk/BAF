package com.example.shop.web;

import com.example.shop.dto.RegistrationForm;
import com.example.shop.service.DuplicateRegistrationException;
import com.example.shop.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

// Страница регистрации: templates/register.html
@Controller
@RequiredArgsConstructor
public class RegistrationController {

    private final RegistrationService registrationService;

    // Пустая форма
    @GetMapping("/register")
    public String form(Model model) {
        model.addAttribute("form", new RegistrationForm());
        return "register";
    }

    // Отправка формы. При ошибке показываем ту же страницу с сообщениями.
    // BindingResult должен стоять сразу после формы, иначе Spring ответит 400
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("form") RegistrationForm form, BindingResult errors) {
        if (errors.hasErrors()) {
            return "register";
        }
        try {
            registrationService.register(form);
        } catch (DuplicateRegistrationException e) {
            errors.rejectValue(e.getField(), "duplicate", e.getMessage());
            return "register";
        } catch (DataIntegrityViolationException e) {
            // два одинаковых запроса одновременно: второй остановила база
            errors.reject("conflict", "Такі дані вже зареєстровані");
            return "register";
        }
        // перенаправление, чтобы обновление страницы не отправило форму ещё раз
        return "redirect:/register?success";
    }
}
