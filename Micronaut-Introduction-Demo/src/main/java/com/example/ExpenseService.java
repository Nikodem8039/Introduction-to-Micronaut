package com.example;

import jakarta.inject.Singleton;

import java.util.List;

@Singleton
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public List<Expense> findAll() {
        return repository.findAllOrderByDateDesc();
    }

    public Expense add(Expense expense) {
        // The database assigns the id, so an id from the client is ignored.
        return repository.save(new Expense(null, expense.description(),
                expense.amount(), expense.category(), expense.date()));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<CategoryTotal> totals() {
        return repository.findTotals();
    }
}
