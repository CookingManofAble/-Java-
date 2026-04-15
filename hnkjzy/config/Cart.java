package com.hnkjzy.config;

import com.hnkjzy.entity.CartItem;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 购物车（存放在 Session 中）
 */
public class Cart implements Serializable {

    /** 购物车商品列表 */
    private List<CartItem> items = new ArrayList<>();

    /**
     * 加入购物车：若商品已存在则增加数量，否则新增
     */
    public void addItem(CartItem newItem) {
        for (CartItem item : items) {
            if (item.getProductId().equals(newItem.getProductId())) {
                item.setQuantity(item.getQuantity() + newItem.getQuantity());
                return;
            }
        }
        items.add(newItem);
    }

    /**
     * 修改商品数量，数量 <= 0 则移除
     */
    public void updateItem(Integer productId, Integer quantity) {
        if (quantity <= 0) {
            removeItem(productId);
            return;
        }
        for (CartItem item : items) {
            if (item.getProductId().equals(productId)) {
                item.setQuantity(quantity);
                return;
            }
        }
    }

    /**
     * 从购物车移除商品
     */
    public void removeItem(Integer productId) {
        items.removeIf(item -> item.getProductId().equals(productId));
    }

    /**
     * 清空购物车
     */
    public void clear() {
        items.clear();
    }

    /**
     * 总金额
     */
    public BigDecimal getTotalPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (CartItem item : items) {
            total = total.add(item.getSubtotal());
        }
        return total;
    }

    /**
     * 总件数
     */
    public int getItemCount() {
        int count = 0;
        for (CartItem item : items) {
            count += item.getQuantity();
        }
        return count;
    }

    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { this.items = items; }
}
