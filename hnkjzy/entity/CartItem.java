package com.hnkjzy.entity;

import java.math.BigDecimal;

/**
 * 购物车项实体（不对应数据库表，存放在 Session 中）
 */
public class CartItem {

    /** 商品ID */
    private Integer productId;

    /** 商品名称 */
    private String productName;

    /** 单价 */
    private BigDecimal price;

    /** 购买数量 */
    private Integer quantity;

    public CartItem() {}

    public CartItem(Integer productId, String productName, BigDecimal price, Integer quantity) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    /**
     * 小计 = 单价 × 数量
     */
    public BigDecimal getSubtotal() {
        return price.multiply(new BigDecimal(quantity));
    }

    // =================== Getter / Setter ===================

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
