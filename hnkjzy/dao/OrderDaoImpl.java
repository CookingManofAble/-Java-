package com.hnkjzy.dao;

import com.hnkjzy.entity.Order;
import com.hnkjzy.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.util.List;

/**
 * 订单 DAO 实现
 */
@Repository
public class OrderDaoImpl implements OrderDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public void save(Order order) {
        String sql = "INSERT INTO orders(order_no, user_id, product_id, quantity, total_price, status) "
                   + "VALUES(?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                order.getOrderNo(),
                order.getUserId(),
                order.getProductId(),
                order.getQuantity(),
                order.getTotalPrice(),
                order.getStatus() == null ? 0 : order.getStatus());
    }

    @Override
    public List<Order> findByUserId(Integer userId) {
        // JOIN 查询商品信息
        String sql = "SELECT o.*, p.name AS p_name, p.price AS p_price, p.image AS p_image "
                   + "FROM orders o LEFT JOIN product p ON o.product_id = p.id "
                   + "WHERE o.user_id = ? ORDER BY o.order_time DESC";
        return jdbcTemplate.query(sql, (ResultSet rs, int rowNum) -> {
            Order order = new Order();
            order.setId(rs.getInt("id"));
            order.setOrderNo(rs.getString("order_no"));
            order.setUserId(rs.getInt("user_id"));
            order.setProductId(rs.getInt("product_id"));
            order.setQuantity(rs.getInt("quantity"));
            order.setTotalPrice(rs.getBigDecimal("total_price"));
            order.setStatus(rs.getInt("status"));
            order.setOrderTime(rs.getTimestamp("order_time"));

            // 关联商品
            Product product = new Product();
            product.setId(rs.getInt("product_id"));
            product.setName(rs.getString("p_name"));
            product.setPrice(rs.getBigDecimal("p_price"));
            product.setImage(rs.getString("p_image"));
            order.setProduct(product);

            return order;
        }, userId);
    }
}
