package com.algaworks.algashop.billing.domain.model.creditcard;

import java.util.Optional;
import java.util.UUID;

//PAREI EM 10:26
public interface CreditCardProviderService {
    LimitedCreditCard register(UUID customerId, String tokenizedCard);
    Optional<LimitedCreditCard> findById(String gatewayCode);
    void delete(String gatewayCode);
}