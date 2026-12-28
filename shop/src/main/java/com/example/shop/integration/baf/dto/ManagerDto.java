package com.example.shop.integration.baf.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Закреплённый менеджер. photo (base64) и photoType необязательны
public record ManagerDto(
        @NotBlank @Size(max = 255) String name,
        @NotBlank @Email @Size(max = 255) String email,
        @NotBlank @Size(max = 30) String phone,
        @Size(max = 1_048_576) byte[] photo,
        String photoType
) {

    // принимаем только JPEG и PNG, тип сверяется с содержимым
    @AssertTrue(message = "photo must be JPEG or PNG")
    public boolean isPhotoCorrect() {
        if (photo == null) {
            return photoType == null;
        }
        if (photo.length < 4) {
            return false;
        }
        boolean jpeg = photo[0] == (byte) 0xFF && photo[1] == (byte) 0xD8;
        boolean png = photo[0] == (byte) 0x89 && photo[1] == 'P' && photo[2] == 'N' && photo[3] == 'G';
        return jpeg && "image/jpeg".equals(photoType) || png && "image/png".equals(photoType);
    }
}
