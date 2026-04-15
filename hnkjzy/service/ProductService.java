package com.hnkjzy.service;

import com.hnkjzy.config.PageResult;
import com.hnkjzy.entity.Product;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品业务接口
 */
public interface ProductService {

    /**
     * 查询所有上架商品（按价格升序）
     */
    List<Product> findAll();

    /**
     * 根据ID查询商品
     */
    Product findById(Integer id);

    /**
     * 按关键字搜索（分页，每页6个）
     */
    PageResult<Product> search(String keyword, int pageNum);

    /**
     * 按价格区间筛选（分页，每页6个）
     */
    PageResult<Product> filterByPrice(BigDecimal minPrice, BigDecimal maxPrice, int pageNum);
}
