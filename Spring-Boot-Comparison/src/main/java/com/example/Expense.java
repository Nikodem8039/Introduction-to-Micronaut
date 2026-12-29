package com.example;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.data.annotation.Id;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Expense(
        @Id Long id,
        @NotBlank String description,
        @NotNull @Positive BigDecimal amount,
        @NotNull Category category,
        @NotNull LocalDate date) {
}
