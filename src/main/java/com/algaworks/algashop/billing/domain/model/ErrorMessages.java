package com.algaworks.algashop.billing.domain.model;

public class ErrorMessages {

    public static final String VALIDATION_ERROR_CUSTOMER_ID_IS_NULL =
            "Customer ID cannot be null";

    public static final String VALIDATION_ERROR_PAYMENT_SETTINGS_IS_NULL =
            "Payment settings cannot be null";

    public static final String VALIDATION_ERROR_PAYMENT_METHOD_IS_NULL =
            "Payment method cannot be null";

    public static final String VALIDATION_ERROR_PAYER_IS_NULL =
            "Payer information cannot be null";

    public static final String VALIDATION_ERROR_ITEMS_IS_EMPTY =
            "Invoice must contain at least one item";

    public static final String VALIDATION_ERROR_ITEM_IS_NULL =
            "Invoice item cannot be null";

    public static final String VALIDATION_ERROR_ITEM_NAME_IS_BLANK =
            "Item name cannot be blank";

    public static final String VALIDATION_ERROR_ITEM_AMOUNT_IS_NULL =
            "Item amount cannot be null";

    public static final String VALIDATION_ERROR_ITEM_AMOUNT_NOT_POSITIVE =
            "Item amount must be greater than zero";

    public static final String VALIDATION_ERROR_EMAIL_IS_INVALID =
            "Email must be valid";
}
