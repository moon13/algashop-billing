package com.algaworks.algashop.billing.presentation;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import static org.hamcrest.Matchers.is;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class InvoiceControllerIT {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    @Test
    void shouldReturnNotFoundWhenInvoiceDoesNotExist() {
        RestAssured.given()
                .accept(MediaType.APPLICATION_PROBLEM_JSON_VALUE)
                .when()
                .get("/api/v1/orders/ORDER-NOT-FOUND/invoice")
                .then()
                .statusCode(HttpStatus.NOT_FOUND.value())
                .body("type", is("/errors/not-found"));
    }

    @Test
    void shouldReturnBadRequestWhenPayerEmailIsInvalid() {
        String requestBody = """
            {
                "customerId": "UUID-VALIDO",
                "paymentSettings": {
                    "method": "GATEWAY_BALANCE"
                },
                "payer": {
                    "name": "John Doe",
                    "email": "email-invalido"
                },
                "items": [
                    {
                        "name": "Notebook",
                        "amount": 1000.00
                    }
                ]
            }
            """;

        RestAssured.given()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .accept(MediaType.APPLICATION_PROBLEM_JSON_VALUE)
                .body(requestBody)
                .when()
                .post("/api/v1/orders/ORDER-TEST/invoice")
                .then()
                .statusCode(HttpStatus.BAD_REQUEST.value());
    }
}