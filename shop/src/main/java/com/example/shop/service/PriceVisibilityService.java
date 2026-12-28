package com.example.shop.service;

import com.example.shop.company.CompanyStatus;
import com.example.shop.dto.ProductPage;
import com.example.shop.dto.ProductView;
import com.example.shop.repository.AppUserRepository;
import com.example.shop.security.ShopUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Кто видит цены: только клиенты одобренных предприятий.
// Каталог и поиск всегда читают товар целиком, лишнее убирается здесь,
// поэтому будущий кеш будет один на всех
@Service
@RequiredArgsConstructor
public class PriceVisibilityService {

    private final AppUserRepository userRepository;

    // user равен null у гостя. Статус читается из базы: BAF меняет его, пока клиент в системе
    public ProductPage forViewer(ProductPage page, ShopUserDetails user) {
        boolean allowed = user != null
                && userRepository.existsByIdAndCompanyStatus(user.getUserId(), CompanyStatus.APPROVED);
        if (allowed) {
            return page;
        }
        return new ProductPage(
                page.items().stream().map(ProductView::withoutPrice).toList(),
                page.page(), page.totalPages(), page.totalItems());
    }
}
