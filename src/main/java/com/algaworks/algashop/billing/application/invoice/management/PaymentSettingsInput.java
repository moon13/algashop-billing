package com.algaworks.algashop.billing.application.invoice.management;


import com.algaworks.algashop.billing.domain.model.invoice.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
import static com.algaworks.algashop.billing.domain.model.ErrorMessages.VALIDATION_ERROR_PAYMENT_METHOD_IS_NULL;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentSettingsInput {

    @NotNull(message = VALIDATION_ERROR_PAYMENT_METHOD_IS_NULL)
    private PaymentMethod method;

    private UUID creditCardId;
}