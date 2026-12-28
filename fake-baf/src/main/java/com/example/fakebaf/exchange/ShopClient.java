package com.example.fakebaf.exchange;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;
import java.util.List;

// HTTP-запросы в магазин. Все отправляет BAF, магазин только отвечает
@Component
public class ShopClient {

    private final RestClient restClient;

    public ShopClient(RestClient.Builder builder,
                      @Value("${shop.base-url}") String baseUrl,
                      @Value("${baf.api-key}") String apiKey) {
        // без таймаутов зависший магазин остановил бы обмен
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(3));
        factory.setReadTimeout(Duration.ofSeconds(10));
        this.restClient = builder
                .baseUrl(baseUrl)
                .defaultHeader("X-Api-Key", apiKey)
                .requestFactory(factory)
                .build();
    }

    public List<ShopCompanyDto> findNewCompanies() {
        return restClient.get()
                .uri("/api/baf/companies/new")
                .retrieve()
                .body(new ParameterizedTypeReference<List<ShopCompanyDto>>() {
                });
    }

    public void acknowledgeCompany(String edrpou) {
        restClient.post()
                .uri("/api/baf/companies/{edrpou}/ack", edrpou)
                .retrieve()
                .toBodilessEntity();
    }

    // пачка товаров, не больше 500
    public ProductBatchResultDto sendProducts(ProductBatchDto batch) {
        return restClient.post()
                .uri("/api/baf/products")
                .body(batch)
                .retrieve()
                .body(ProductBatchResultDto.class);
    }

    public void sendDecision(CompanyDecisionDto decision) {
        restClient.post()
                .uri("/api/baf/companies")
                .body(decision)
                .retrieve()
                .toBodilessEntity();
    }
}
