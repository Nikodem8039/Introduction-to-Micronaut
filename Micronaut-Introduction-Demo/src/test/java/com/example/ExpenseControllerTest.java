package com.example;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.client.exceptions.HttpClientResponseException;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@MicronautTest
class ExpenseControllerTest {

    @Inject
    @Client("/expenses")
    HttpClient client;

    @Inject
    ExpenseRepository repository;

    @Test
    void keepsTheCents() {
        Expense saved = client.toBlocking().retrieve(
                HttpRequest.POST("/", expense("4.50")), Expense.class);

        BigDecimal amount = repository.findById(saved.id())
                .orElseThrow().amount();
        assertEquals(new BigDecimal("4.50"), amount);
    }

    @Test
    void rejectsANegativeAmount() {
        var error = assertThrows(HttpClientResponseException.class,
                () -> client.toBlocking().exchange(
                        HttpRequest.POST("/", expense("-1"))));

        assertEquals(HttpStatus.BAD_REQUEST, error.getStatus());
    }

    @Test
    void doesNotReplaceAnExistingExpense() {
        Expense first = client.toBlocking().retrieve(
                HttpRequest.POST("/", expense("4.50")), Expense.class);
        Expense sameId = new Expense(first.id(), "Tea", new BigDecimal("3.00"),
                Category.FOOD, LocalDate.of(2026, 12, 2));

        Expense second = client.toBlocking().retrieve(
                HttpRequest.POST("/", sameId), Expense.class);

        assertNotEquals(first.id(), second.id());
        assertEquals("Coffee", repository.findById(first.id())
                .orElseThrow().description());
    }

    private Expense expense(String amount) {
        return new Expense(null, "Coffee", new BigDecimal(amount),
                Category.FOOD, LocalDate.of(2026, 12, 1));
    }
}
