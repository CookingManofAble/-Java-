package com.hnkjzy.service;

import com.hnkjzy.config.Cart;
import com.hnkjzy.entity.Order;

import java.util.List;

/**
 * 订单业务接口
 */
public interface OrderService {

    /**
     * 提交订单（事务：扣余额 + 扣库存 + 生成订单）
     *
     * @param userId 用户ID
     * @param cart   购物车（可能包含多个商品）
     * @return 生成的订单号
     */
    String submitOrder(Integer userId, Cart cart);

    /**
     * 根据用户ID查询订单列表
     */
    List<Order> findByUserId(Integer userId);
}
