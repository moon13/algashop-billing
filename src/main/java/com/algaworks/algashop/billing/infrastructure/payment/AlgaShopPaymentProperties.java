package com.algaworks.algashop.billing.infrastructure.payment;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@ConfigurationProperties("algashop.integrations.payment")
@Data
@Validated
public class AlgaShopPaymentProperties {

     @NotNull
    private AlgaShopPaymentProvider provider;

     @NotNull
     @Valid
     private FastPayProperties fastPay;

     public enum AlgaShopPaymentProvider {

         FAKE,
         FASTPAY
     }

     @Validated
     @Data
     public static class FastPayProperties {
         @NotBlank
         private String hostName;

         @NotBlank
         private String privateToken;

     }
}
