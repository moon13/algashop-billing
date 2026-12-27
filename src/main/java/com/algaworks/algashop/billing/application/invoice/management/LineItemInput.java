package com.algaworks.algashop.billing.application.invoice.management;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import static com.algaworks.algashop.billing.domain.model.ErrorMessages.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LineItemInput {

    @NotBlank(message = VALIDATION_ERROR_ITEM_NAME_IS_BLANK)
    private String name;

    @NotNull(message = VALIDATION_ERROR_ITEM_AMOUNT_IS_NULL)
    @Positive(message = VALIDATION_ERROR_ITEM_AMOUNT_NOT_POSITIVE)
    private BigDecimal amount;
}