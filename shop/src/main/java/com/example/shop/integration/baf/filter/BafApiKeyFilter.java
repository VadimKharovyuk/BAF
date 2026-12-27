package com.example.shop.integration.baf.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/**
 * Пропускает запрос дальше, только если в заголовке X-Api-Key верный ключ.
 */
@Slf4j
public class BafApiKeyFilter extends OncePerRequestFilter {

    private static final String HEADER = "X-Api-Key";

    private final byte[] apiKey;

    // Без ключа приложение не стартует, чтобы не работать без защиты
    public BafApiKeyFilter(String apiKey) {
        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException("BAF_API_KEY is empty");
        }
        this.apiKey = apiKey.getBytes(StandardCharsets.UTF_8);
    }

    // Проверяет ключ до того, как запрос попадёт в контроллер
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String received = request.getHeader(HEADER);

        if (received == null) {
            reject(request, response, "missing " + HEADER);
            return;
        }
        // isEqual сравнивает за постоянное время: по скорости ответа ключ не подобрать
        if (!MessageDigest.isEqual(apiKey, received.getBytes(StandardCharsets.UTF_8))) {
            reject(request, response, "wrong " + HEADER);
            return;
        }
        filterChain.doFilter(request, response);
    }

    // Отвечает 401 и пишет причину отказа в лог
    private void reject(HttpServletRequest request, HttpServletResponse response, String reason)
            throws IOException {
        log.warn("401 {} {}: {}", request.getMethod(), request.getRequestURI(), reason);
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\":\"" + reason + "\"}");
    }
}
