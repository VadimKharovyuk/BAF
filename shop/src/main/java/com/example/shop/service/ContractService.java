package com.example.shop.service;

import com.example.shop.dto.ContractView;
import com.example.shop.dto.StoredFile;
import com.example.shop.repository.ContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

// Договор глазами клиента: только чтение
@Service
@RequiredArgsConstructor
public class ContractService {

    private final ContractRepository contractRepository;

    // пусто, пока BAF не прислал договор
    public Optional<ContractView> findContract(Long userId) {
        return contractRepository.findView(userId);
    }

    public StoredFile getFile(Long userId) {
        return contractRepository.findFile(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public StoredFile getManagerPhoto(Long userId) {
        return contractRepository.findManagerPhoto(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
