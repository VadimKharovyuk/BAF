package com.example.fakebaf.contract;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.io.IOException;

// Страница договора на дашборде: templates/contract-form.html
@Controller
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @GetMapping("/companies/{externalId}/contract")
    public String form(@PathVariable String externalId, Model model) {
        model.addAttribute("company", contractService.getCompany(externalId));
        model.addAttribute("form", contractService.formFor(externalId));
        return "contract-form";
    }

    @PostMapping("/companies/{externalId}/contract")
    public String save(@PathVariable String externalId,
                       @Valid @ModelAttribute("form") ContractForm form, BindingResult errors,
                       Model model) throws IOException {
        if (errors.hasErrors()) {
            model.addAttribute("company", contractService.getCompany(externalId));
            return "contract-form";
        }
        contractService.approve(externalId, form);
        return "redirect:/";
    }
}
