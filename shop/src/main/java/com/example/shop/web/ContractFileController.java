package com.example.shop.web;

import com.example.shop.dto.StoredFile;
import com.example.shop.security.ShopUserDetails;
import com.example.shop.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Файлы из кабинета. Адреса начинаются с /account/, поэтому открыты только вошедшим
@RestController
@RequiredArgsConstructor
public class ContractFileController {

    private final ContractService contractService;

    @GetMapping("/account/contract.pdf")
    public ResponseEntity<byte[]> contract(@AuthenticationPrincipal ShopUserDetails user) {
        return file(contractService.getFile(user.getUserId()),
                ContentDisposition.attachment().filename("dogovir.pdf").build());
    }

    @GetMapping("/account/manager-photo")
    public ResponseEntity<byte[]> managerPhoto(@AuthenticationPrincipal ShopUserDetails user) {
        return file(contractService.getManagerPhoto(user.getUserId()), ContentDisposition.inline().build());
    }

    private ResponseEntity<byte[]> file(StoredFile file, ContentDisposition disposition) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, file.contentType())
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .body(file.content());
    }
}
