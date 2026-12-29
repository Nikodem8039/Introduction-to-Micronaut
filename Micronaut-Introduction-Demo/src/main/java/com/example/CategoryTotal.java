package com.example;

import io.micronaut.serde.annotation.Serdeable;

import java.math.BigDecimal;

@Serdeable
public record CategoryTotal(Category category, BigDecimal total) {
}
