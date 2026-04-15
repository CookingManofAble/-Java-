package com.hnkjzy.dao;

import com.hnkjzy.entity.User;

/**
 * 用户数据访问接口
 */
public interface UserDao {

    /**
     * 根据用户名查询用户
     */
    User findByUsername(String username);

    /**
     * 根据ID查询用户
     */
    User findById(Integer id);

    /**
     * 新增用户
     */
    void save(User user);

    /**
     * 扣减余额
     *
     * @param userId 用户ID
     * @param amount 扣减金额
     */
    void deductBalance(Integer userId, java.math.BigDecimal amount);

    /**
     * 更新用户头像
     */
    void updateAvatar(Integer userId, String avatarPath);
}
