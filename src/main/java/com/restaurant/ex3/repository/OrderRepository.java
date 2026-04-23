package com.restaurant.ex3.repository;

import com.restaurant.ex3.entity.Order;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    private final JdbcTemplate jdbcTemplate;

    public OrderRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Order order) {
        jdbcTemplate.update(
                "INSERT INTO orders(customer_name, product_name) VALUES (?, ?)",
                order.getCustomerName(), order.getProductName()
        );
    }
}
