package com.example.shop.integration.baf.config;

import com.example.shop.integration.baf.filter.BafApiKeyFilter;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Подключает проверку ключа к адресам, которыми пользуется BAF
@Configuration
public class BafFilterConfig {

    // фильтр работает только на адресах /api/baf/*, остальные открыты
    @Bean
    public FilterRegistrationBean<BafApiKeyFilter> bafApiKeyFilter(@Value("${baf.api-key}") String apiKey) {
        FilterRegistrationBean<BafApiKeyFilter> registration =
                new FilterRegistrationBean<>(new BafApiKeyFilter(apiKey));
        registration.addUrlPatterns("/api/baf/*");
        return registration;
    }
}
