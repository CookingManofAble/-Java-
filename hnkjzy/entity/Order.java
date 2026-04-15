package com.hnkjzy.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单实体类（对应 orders 表）
 */
public class Order {

    private Integer id;

    /** 唯一订单号，格式：ORDER + 时间戳 + 随机数 */
    private String orderNo;

    private Integer userId;

    private Integer productId;

    private Integer quantity;

    private BigDecimal totalPrice;

    /** 状态：0=待支付，1=已支付 */
    private Integer status;

    private Date orderTime;

    /** 关联商品对象（JOIN 查询时使用） */
    private Product product;

    // =================== Getter / Setter ===================

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Date getOrderTime() { return orderTime; }
    public void setOrderTime(Date orderTime) { this.orderTime = orderTime; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}
