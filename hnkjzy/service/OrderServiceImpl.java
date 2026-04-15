package com.hnkjzy.service;

import com.hnkjzy.config.Cart;
import com.hnkjzy.dao.OrderDao;
import com.hnkjzy.dao.ProductDao;
import com.hnkjzy.dao.UserDao;
import com.hnkjzy.entity.CartItem;
import com.hnkjzy.entity.Order;
import com.hnkjzy.entity.Product;
import com.hnkjzy.entity.User;
import com.hnkjzy.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

/**
 * 订单业务实现
 * 下单逻辑必须在同一个事务中完成：扣余额 → 扣库存 → 生成订单记录
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private ProductDao productDao;

    @Autowired
    private OrderDao orderDao;

    /**
     * 提交订单（事务管理）
     * - 余额不足：抛出异常，全部回滚
     * - 库存不足：抛出异常，全部回滚
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public String submitOrder(Integer userId, Cart cart) {
        // 1. 查询用户余额
        User user = userDao.findById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }

        BigDecimal totalAmount = cart.getTotalPrice();

        // 2. 验证余额是否充足
        if (user.getBalance().compareTo(totalAmount) < 0) {
            throw new BusinessException("余额不足，当前余额：¥" + user.getBalance() + "，需要：¥" + totalAmount);
        }

        // 3. 对每个商品检查库存并执行操作
        for (CartItem item : cart.getItems()) {
            Product product = productDao.findById(item.getProductId());
            if (product == null) {
                throw new BusinessException("商品不存在：" + item.getProductName());
            }
            if (product.getStock() < item.getQuantity()) {
                throw new BusinessException("商品 [" + product.getName() + "] 库存不足，剩余库存：" + product.getStock());
            }
        }

        // 4. 扣减用户余额（一次性扣减总金额）
        userDao.deductBalance(userId, totalAmount);

        // 5. 生成唯一订单号
        String orderNo = generateOrderNo();

        // 6. 对每个购物车项：扣库存 + 生成订单记录
        for (CartItem item : cart.getItems()) {
            // 扣减库存
            productDao.deductStock(item.getProductId(), item.getQuantity());

            // 生成订单记录
            Order order = new Order();
            order.setOrderNo(orderNo + "_" + item.getProductId());
            order.setUserId(userId);
            order.setProductId(item.getProductId());
            order.setQuantity(item.getQuantity());
            order.setTotalPrice(item.getSubtotal());
            order.setStatus(0); // 0=待支付
            orderDao.save(order);
        }

        return orderNo;
    }

    @Override
    public List<Order> findByUserId(Integer userId) {
        return orderDao.findByUserId(userId);
    }

    /**
     * 生成唯一订单号：ORDER + 时间戳 + 4位随机数
     */
    private String generateOrderNo() {
        int random = new Random().nextInt(9000) + 1000;
        return "ORDER" + System.currentTimeMillis() + random;
    }
}
