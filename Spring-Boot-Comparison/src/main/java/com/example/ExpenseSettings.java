package com.example;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("expenses")
public record ExpenseSettings(String currency) {
}
