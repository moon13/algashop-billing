package com.algaworks.algashop.billing.application.invoice.management;


import com.algaworks.algashop.billing.domain.model.creditcard.CreditCardNotFoundException;
import com.algaworks.algashop.billing.domain.model.creditcard.CreditCardRepository;
import com.algaworks.algashop.billing.domain.model.invoice.*;
import com.algaworks.algashop.billing.domain.model.invoice.payment.Payment;
import com.algaworks.algashop.billing.domain.model.invoice.payment.PaymentGatewayService;
import com.algaworks.algashop.billing.domain.model.invoice.payment.PaymentRequest;
import com.algaworks.algashop.billing.domain.model.invoice.payment.PaymentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class InvoiceManagementApplicationService {

    private final PaymentGatewayService paymentGatewayService;
    private final InvoicingService invoicingService;
    private final InvoiceRepository invoiceRepository;
    private final CreditCardRepository creditCardRepository;

    @Transactional
    public UUID generate(GenerateInvoiceInput input) {
        PaymentSettingsInput paymentSettings = input.getPaymentSettings();

        verifyCreditCardId(input.getCustomerId(), paymentSettings);

        Payer payer = convertToPayer(input.getPayer());
        Set<LineItem> items = convertToLineItems(input.getItems());

        Invoice invoice = invoicingService.issue(input.getOrderId(), input.getCustomerId(), payer, items);
        invoice.changePaymentSettings(paymentSettings.getMethod(), paymentSettings.getCreditCardId());

        invoiceRepository.saveAndFlush(invoice);

        return invoice.getId();
    }

    @Transactional
    public void processPayment(UUID invoiceId){
        Invoice invoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new InvoiceNotFoundException());

        PaymentRequest paymentRequest = toPaymentRequest(invoice);

        Payment payment = paymentGatewayService.capture(paymentRequest);

        invoicingService.assignPayment(invoice, payment);

        invoiceRepository.saveAndFlush(invoice);

    }

    private PaymentRequest toPaymentRequest(Invoice invoice) {
            return PaymentRequest.builder()
                    .amount(invoice.getTotalAmount())
                    .method(invoice.getPaymentSettings().getMethod())
                    .creditCardId(invoice.getPaymentSettings().getCreditCardId())
                    .payer(invoice.getPayer())
                    .invoiceId(invoice.getId())
                    .build();

    }

    private Set<LineItem> convertToLineItems(List<LineItemInput> itemsInput) {
        Set<LineItem> lineItems = new LinkedHashSet<>();
        int itemNumber = 1;
        for (LineItemInput itemInput : itemsInput) {
            lineItems.add(LineItem.builder()
                    .number(itemNumber)
                    .name(itemInput.getName())
                    .amount(itemInput.getAmount())
                    .build());
            itemNumber++;
        }
        return lineItems;
    }

    private Payer convertToPayer(PayerData payerData) {
        AddressData addressData = payerData.getAddress();

        return Payer.builder()
                .fullName(payerData.getFullName())
                .email(payerData.getEmail())
                .document(payerData.getDocument())
                .phone(payerData.getPhone())
                .address(Address.builder()
                        .city(addressData.getCity())
                        .state(addressData.getState())
                        .neighborhood(addressData.getNeighborhood())
                        .complement(addressData.getComplement())
                        .zipCode(addressData.getZipCode())
                        .street(addressData.getStreet())
                        .number(addressData.getNumber())
                        .build())
                .build();
    }

    private void verifyCreditCardId(UUID customerId, PaymentSettingsInput paymentSettings) {
        if (paymentSettings.getMethod() != PaymentMethod.CREDIT_CARD) {
            //Ignora caso fluxo não seja de cartão
            return;
        }

        UUID creditCardId = paymentSettings.getCreditCardId();
        if (creditCardId == null) {
            throw new CreditCardNotFoundException();
        }

        if (creditCardRepository.findByCustomerIdAndId(customerId, creditCardId).isEmpty()) {
            throw new CreditCardNotFoundException();
        }
    }

    @Transactional
    public void updatePaymentStatus(UUID invoiceId, PaymentStatus paymentStatus) {
        Invoice invoice = invoiceRepository.findById(invoiceId).orElseThrow(() -> new InvoiceNotFoundException());
        invoice.updatePaymentStatus(paymentStatus);
        invoiceRepository.saveAndFlush(invoice);

    }
}