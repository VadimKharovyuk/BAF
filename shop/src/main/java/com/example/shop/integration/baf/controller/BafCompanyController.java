package com.example.shop.integration.baf.controller;

import com.example.shop.integration.baf.dto.CompanyDecisionRequest;
import com.example.shop.integration.baf.dto.NewCompanyDto;
import com.example.shop.integration.baf.service.BafCompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Адреса BAF для заявок на регистрацию
@RestController
@RequestMapping("/api/baf/companies")
@RequiredArgsConstructor
public class BafCompanyController {

    private final BafCompanyService companyService;

    @GetMapping("/new")
    public List<NewCompanyDto> findNew(@RequestParam(defaultValue = "50") int limit) {
        return companyService.findNew(limit);
    }

    @PostMapping("/{edrpou}/ack")
    public void acknowledge(@PathVariable String edrpou) {
        companyService.acknowledge(edrpou);
    }

    @PostMapping
    public void decide(@Valid @RequestBody CompanyDecisionRequest request) {
        companyService.decide(request);
    }
}
