package com.hnkjzy.service;

import com.hnkjzy.config.PageResult;
import com.hnkjzy.dao.ProductDao;
import com.hnkjzy.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品业务实现
 */
@Service
public class ProductServiceImpl implements ProductService {

    /** 每页显示商品数量 */
    private static final int PAGE_SIZE = 6;

    @Autowired
    private ProductDao productDao;

    @Override
    public List<Product> findAll() {
        return productDao.findAll();
    }

    @Override
    public Product findById(Integer id) {
        return productDao.findById(id);
    }

    @Override
    public PageResult<Product> search(String keyword, int pageNum) {
        if (pageNum < 1) pageNum = 1;
        int offset = (pageNum - 1) * PAGE_SIZE;
        List<Product> data = productDao.findByKeyword(keyword, offset, PAGE_SIZE);
        long total = productDao.countByKeyword(keyword);
        return new PageResult<>(data, total, pageNum, PAGE_SIZE);
    }

    @Override
    public PageResult<Product> filterByPrice(BigDecimal minPrice, BigDecimal maxPrice, int pageNum) {
        if (pageNum < 1) pageNum = 1;
        int offset = (pageNum - 1) * PAGE_SIZE;
        List<Product> data = productDao.findByPrice(minPrice, maxPrice, offset, PAGE_SIZE);
        long total = productDao.countByPrice(minPrice, maxPrice);
        return new PageResult<>(data, total, pageNum, PAGE_SIZE);
    }
}
