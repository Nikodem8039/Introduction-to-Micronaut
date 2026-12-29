package com.example;

import io.micronaut.context.annotation.ConfigurationProperties;

@ConfigurationProperties("expenses")
public record ExpenseSettings(String currency) {
}
