package com.hnkjzy.entity;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品实体类
 */
public class Product {

    private Integer id;

    /** 商品名：非空，1-100位 */
    @NotBlank(message = "商品名不能为空")
    @Size(min = 1, max = 100, message = "商品名长度必须在1-100位之间")
    private String name;

    /** 价格：大于0，小于9999 */
    @NotNull(message = "价格不能为空")
    @DecimalMin(value = "0.01", message = "价格必须大于0")
    @DecimalMax(value = "9999.00", message = "价格必须小于9999")
    private BigDecimal price;

    /** 库存：大于等于0 */
    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能小于0")
    private Integer stock;

    private String image;

    private String description;

    /** 状态：1=上架，0=下架 */
    private Integer status;

    private Date createdTime;

    // =================== Getter / Setter ===================

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Date getCreatedTime() { return createdTime; }
    public void setCreatedTime(Date createdTime) { this.createdTime = createdTime; }
}
