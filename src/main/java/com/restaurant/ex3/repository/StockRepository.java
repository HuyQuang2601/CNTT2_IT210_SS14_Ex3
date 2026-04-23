package com.restaurant.ex3.repository;

import com.restaurant.ex3.entity.Stock;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class StockRepository {
    private final JdbcTemplate jdbcTemplate;

    public StockRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Stock> stockMapper = (rs, rowNum) -> {
        Stock s = new Stock();
        s.setId(rs.getLong("id"));
        s.setProductName(rs.getString("product_name"));
        s.setQuantity(rs.getInt("quantity"));
        s.setVersion(rs.getInt("version"));
        return s;
    };

    public Stock findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM stock WHERE id = ?", stockMapper, id);
    }

    public int updateStockOptimistic(Long id, int newQty, int oldVersion) {
        return jdbcTemplate.update(
                "UPDATE stock SET quantity = ?, version = version + 1 WHERE id = ? AND version = ?",
                newQty, id, oldVersion
        );
    }
    public Stock findByIdForUpdate(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM stock WHERE id = ? FOR UPDATE", stockMapper, id);
    }
}
