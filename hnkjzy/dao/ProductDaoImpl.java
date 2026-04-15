package com.hnkjzy.dao;

import com.hnkjzy.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品 DAO 实现
 */
@Repository
public class ProductDaoImpl implements ProductDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<Product> findAll() {
        String sql = "SELECT * FROM product WHERE status = 1 ORDER BY price ASC";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Product.class));
    }

    @Override
    public Product findById(Integer id) {
        String sql = "SELECT * FROM product WHERE id = ?";
        List<Product> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Product.class), id);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<Product> findByKeyword(String keyword, int offset, int pageSize) {
        String sql = "SELECT * FROM product WHERE status = 1 AND name LIKE ? ORDER BY price ASC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Product.class),
                "%" + keyword + "%", pageSize, offset);
    }

    @Override
    public long countByKeyword(String keyword) {
        String sql = "SELECT COUNT(*) FROM product WHERE status = 1 AND name LIKE ?";
        Long count = jdbcTemplate.queryForObject(sql, Long.class, "%" + keyword + "%");
        return count == null ? 0 : count;
    }

    @Override
    public List<Product> findByPrice(BigDecimal minPrice, BigDecimal maxPrice, int offset, int pageSize) {
        String sql = "SELECT * FROM product WHERE status = 1 AND price BETWEEN ? AND ? ORDER BY price ASC LIMIT ? OFFSET ?";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Product.class),
                minPrice, maxPrice, pageSize, offset);
    }

    @Override
    public long countByPrice(BigDecimal minPrice, BigDecimal maxPrice) {
        String sql = "SELECT COUNT(*) FROM product WHERE status = 1 AND price BETWEEN ? AND ?";
        Long count = jdbcTemplate.queryForObject(sql, Long.class, minPrice, maxPrice);
        return count == null ? 0 : count;
    }

    @Override
    public void deductStock(Integer productId, Integer quantity) {
        String sql = "UPDATE product SET stock = stock - ? WHERE id = ?";
        jdbcTemplate.update(sql, quantity, productId);
    }
}
