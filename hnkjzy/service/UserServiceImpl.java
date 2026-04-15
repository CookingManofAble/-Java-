package com.hnkjzy.service;

import com.hnkjzy.dao.UserDao;
import com.hnkjzy.entity.User;
import com.hnkjzy.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户业务实现
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public User login(String username, String password) {
        User user = userDao.findByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            return null;
        }
        return user;
    }

    @Override
    public void register(User user) {
        // 检查用户名是否已存在
        User existing = userDao.findByUsername(user.getUsername());
        if (existing != null) {
            throw new BusinessException("用户名已存在，请换一个用户名");
        }
        userDao.save(user);
    }

    @Override
    public User findById(Integer id) {
        return userDao.findById(id);
    }

    @Override
    public void updateAvatar(Integer userId, String avatarPath) {
        userDao.updateAvatar(userId, avatarPath);
    }
}
