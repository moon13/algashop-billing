package com.algaworks.algashop.billing.application.invoice.management;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;
import java.util.UUID;

import static com.algaworks.algashop.billing.domain.model.ErrorMessages.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GenerateInvoiceInput{
    private String orderId;

    @NotNull(message = VALIDATION_ERROR_CUSTOMER_ID_IS_NULL)
    private UUID customerId;

    @NotNull(message = VALIDATION_ERROR_PAYMENT_SETTINGS_IS_NULL)
    @Valid
    private PaymentSettingsInput paymentSettings;

    @NotNull(message = VALIDATION_ERROR_PAYER_IS_NULL)
    @Valid
    private PayerData payer;

    @NotEmpty(message = VALIDATION_ERROR_ITEMS_IS_EMPTY)
    private List<
            @NotNull(message = VALIDATION_ERROR_ITEM_IS_NULL)
            @Valid LineItemInput
            > items;
}
