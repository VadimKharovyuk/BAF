package com.example.shop.web;

import com.example.shop.security.ShopUserDetails;
import com.example.shop.service.AccountService;
import com.example.shop.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// Личный кабинет: templates/account.html. Открыт только вошедшим
@Controller
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final ContractService contractService;

    // id берётся из сессии, а не из адреса: чужой кабинет открыть нельзя
    @GetMapping("/account")
    public String account(@AuthenticationPrincipal ShopUserDetails user, Model model) {
        model.addAttribute("account", accountService.getAccount(user.getUserId()));
        model.addAttribute("contract", contractService.findContract(user.getUserId()).orElse(null));
        return "account";
    }
}
