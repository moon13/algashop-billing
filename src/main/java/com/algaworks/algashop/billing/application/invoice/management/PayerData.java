package com.algaworks.algashop.billing.application.invoice.management;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.Email;
import static com.algaworks.algashop.billing.domain.model.ErrorMessages.VALIDATION_ERROR_EMAIL_IS_INVALID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PayerData {
    @NotBlank
    private String fullName;
    @NotBlank
    private String document;
    @NotBlank
    @Email(message = VALIDATION_ERROR_EMAIL_IS_INVALID)
    private String email;
    @NotBlank
    private String phone;
    @NotNull
    @Valid
    private AddressData address;
}
