package com.hnkjzy.dao;

import com.hnkjzy.entity.Order;

import java.util.List;

/**
 * 订单数据访问接口
 */
public interface OrderDao {

    /**
     * 保存订单
     */
    void save(Order order);

    /**
     * 根据用户ID查询所有订单（含商品信息，按时间降序）
     */
    List<Order> findByUserId(Integer userId);
}
