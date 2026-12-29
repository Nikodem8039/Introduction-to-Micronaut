package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureMockMvc
class ExpenseControllerTest {

    @Autowired
    MockMvcTester mvc;

    @Autowired
    ExpenseRepository repository;

    @Test
    void keepsTheCents() {
        assertThat(post("4.50")).hasStatus(HttpStatus.CREATED);

        assertThat(repository.findAll())
                .extracting(Expense::amount)
                .contains(new BigDecimal("4.50"));
    }

    @Test
    void rejectsANegativeAmount() {
        assertThat(post("-1")).hasStatus(HttpStatus.BAD_REQUEST);
    }

    @Test
    void doesNotReplaceAnExistingExpense() {
        Expense first = repository.save(new Expense(null, "Coffee",
                new BigDecimal("4.50"), Category.FOOD, LocalDate.of(2026, 12, 1)));
        long before = repository.count();

        assertThat(mvc.post().uri("/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"id": %d, "description": "Tea", "amount": 3.00,
                         "category": "FOOD", "date": "2026-12-02"}"""
                        .formatted(first.id())))
                .hasStatus(HttpStatus.CREATED);

        assertThat(repository.count()).isEqualTo(before + 1);
        assertThat(repository.findById(first.id()))
                .hasValueSatisfying(e -> assertThat(e.description()).isEqualTo("Coffee"));
    }

    private MockMvcTester.MockMvcRequestBuilder post(String amount) {
        return mvc.post().uri("/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"description": "Coffee", "amount": %s,
                         "category": "FOOD", "date": "2026-12-01"}"""
                        .formatted(amount));
    }
}
