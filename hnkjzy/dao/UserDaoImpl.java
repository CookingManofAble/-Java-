package com.hnkjzy.dao;

import com.hnkjzy.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * 用户 DAO 实现
 */
@Repository
public class UserDaoImpl implements UserDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public User findByUsername(String username) {
        String sql = "SELECT * FROM user WHERE username = ?";
        List<User> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), username);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public User findById(Integer id) {
        String sql = "SELECT * FROM user WHERE id = ?";
        List<User> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), id);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public void save(User user) {
        String sql = "INSERT INTO user(username, password, nickname, phone, address, balance) VALUES(?,?,?,?,?,0)";
        jdbcTemplate.update(sql,
                user.getUsername(),
                user.getPassword(),
                user.getNickname(),
                user.getPhone(),
                user.getAddress());
    }

    @Override
    public void deductBalance(Integer userId, BigDecimal amount) {
        String sql = "UPDATE user SET balance = balance - ? WHERE id = ?";
        jdbcTemplate.update(sql, amount, userId);
    }

    @Override
    public void updateAvatar(Integer userId, String avatarPath) {
        String sql = "UPDATE user SET avatar = ? WHERE id = ?";
        jdbcTemplate.update(sql, avatarPath, userId);
    }
}
