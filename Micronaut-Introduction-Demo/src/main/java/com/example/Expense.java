package com.example;

import io.micronaut.core.annotation.Nullable;
import io.micronaut.data.annotation.GeneratedValue;
import io.micronaut.data.annotation.Id;
import io.micronaut.data.annotation.MappedEntity;
import io.micronaut.data.annotation.MappedProperty;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

@Serdeable
@MappedEntity
public record Expense(
        @Id @GeneratedValue @Nullable Long id,
        @NotBlank String description,
        @NotNull @Positive
        @MappedProperty(definition = "DECIMAL(10, 2)")
        BigDecimal amount,
        @NotNull Category category,
        @NotNull LocalDate date) {
}
