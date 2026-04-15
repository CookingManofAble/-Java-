package com.hnkjzy.dao;

import com.hnkjzy.entity.Product;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品数据访问接口
 */
public interface ProductDao {

    /**
     * 查询所有上架商品（status=1），按价格升序
     */
    List<Product> findAll();

    /**
     * 根据ID查询商品
     */
    Product findById(Integer id);

    /**
     * 按关键字模糊搜索商品（分页）
     */
    List<Product> findByKeyword(String keyword, int offset, int pageSize);

    /**
     * 按关键字统计总数
     */
    long countByKeyword(String keyword);

    /**
     * 按价格区间筛选（分页）
     */
    List<Product> findByPrice(BigDecimal minPrice, BigDecimal maxPrice, int offset, int pageSize);

    /**
     * 按价格区间统计总数
     */
    long countByPrice(BigDecimal minPrice, BigDecimal maxPrice);

    /**
     * 扣减库存
     *
     * @param productId 商品ID
     * @param quantity  扣减数量
     */
    void deductStock(Integer productId, Integer quantity);
}
