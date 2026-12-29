package com.example;

import io.micronaut.http.HttpStatus;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.annotation.Status;
import io.micronaut.scheduling.TaskExecutors;
import io.micronaut.scheduling.annotation.ExecuteOn;
import jakarta.validation.Valid;

import java.util.List;

@Controller("/expenses")
@ExecuteOn(TaskExecutors.BLOCKING)
public class ExpenseController {

    private final ExpenseService service;
    private final ExpenseSettings settings;

    public ExpenseController(ExpenseService service, ExpenseSettings settings) {
        this.service = service;
        this.settings = settings;
    }

    @Get
    public List<Expense> findAll() {
        return service.findAll();
    }

    @Post
    @Status(HttpStatus.CREATED)
    public Expense add(@Body @Valid Expense expense) {
        return service.add(expense);
    }

    @Delete("/{id}")
    @Status(HttpStatus.NO_CONTENT)
    public void delete(Long id) {
        service.delete(id);
    }

    @Get("/totals")
    public List<CategoryTotal> totals() {
        return service.totals();
    }

    @Get("/currency")
    @Produces(MediaType.TEXT_PLAIN)
    public String currency() {
        return settings.currency();
    }
}
