package com.example.fakebaf.dashboard;

import com.example.fakebaf.company.BafCompanyRepository;
import com.example.fakebaf.company.BafCompanyStatus;
import com.example.fakebaf.exchange.CompanyExchangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Дашборд "бухгалтера": templates/dashboard.html
@Controller
@RequiredArgsConstructor
public class DashboardController {

    private final BafCompanyRepository repository;
    private final CompanyExchangeService exchangeService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("companies", repository.findTop100ByOrderByReceivedAtDesc());
        return "dashboard";
    }

    // Не ждать расписания
    @PostMapping("/companies/fetch")
    public String fetch() {
        exchangeService.exchange();
        return "redirect:/";
    }

    @PostMapping("/companies/{externalId}/status")
    public String decide(@PathVariable String externalId, @RequestParam BafCompanyStatus status) {
        exchangeService.decide(externalId, status);
        return "redirect:/";
    }
}
