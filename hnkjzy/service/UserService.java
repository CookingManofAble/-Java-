package com.hnkjzy.service;

import com.hnkjzy.entity.User;

/**
 * 用户业务接口
 */
public interface UserService {

    /**
     * 用户登录：返回用户信息，失败返回 null
     */
    User login(String username, String password);

    /**
     * 用户注册：用户名重复则抛 BusinessException
     */
    void register(User user);

    /**
     * 根据ID查询用户
     */
    User findById(Integer id);

    /**
     * 更新用户头像
     */
    void updateAvatar(Integer userId, String avatarPath);
}
