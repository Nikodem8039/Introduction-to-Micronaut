package com.example;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ExpenseRepository extends CrudRepository<Expense, Long> {

    List<Expense> findAllByOrderByDateDesc();

    @Query("""
            SELECT category, SUM(amount) AS total
            FROM expense GROUP BY category ORDER BY category""")
    List<CategoryTotal> findTotals();
}
