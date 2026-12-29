package com.example;

import io.micronaut.data.annotation.Query;
import io.micronaut.data.jdbc.annotation.JdbcRepository;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.repository.CrudRepository;

import java.util.List;

@JdbcRepository(dialect = Dialect.H2)
public interface ExpenseRepository extends CrudRepository<Expense, Long> {

    List<Expense> findAllOrderByDateDesc();

    @Query("""
            SELECT category, SUM(amount) AS total
            FROM expense GROUP BY category ORDER BY category""")
    List<CategoryTotal> findTotals();
}
