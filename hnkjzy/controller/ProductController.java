package com.hnkjzy.controller;

import com.hnkjzy.config.PageResult;
import com.hnkjzy.entity.Product;
import com.hnkjzy.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品控制器
 * 处理商品列表、详情、搜索、价格筛选
 */
@Controller
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    // ===================== 商品列表（含搜索和价格筛选） =====================

    /**
     * GET /product/list -> 商品列表
     * 支持：keyword（关键词搜索）、minPrice+maxPrice（价格筛选）、page（分页）
     */
    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) BigDecimal minPrice,
                       @RequestParam(required = false) BigDecimal maxPrice,
                       @RequestParam(defaultValue = "1") int page,
                       Model model) {

        if (keyword != null && !keyword.trim().isEmpty()) {
            // 关键词搜索（分页）
            PageResult<Product> pageResult = productService.search(keyword.trim(), page);
            model.addAttribute("products", pageResult.getData());
            model.addAttribute("pageResult", pageResult);
            model.addAttribute("pageNum", page);
            model.addAttribute("total", pageResult.getTotal());
            model.addAttribute("keyword", keyword);
        } else if (minPrice != null && maxPrice != null) {
            // 价格区间筛选（分页）
            PageResult<Product> pageResult = productService.filterByPrice(minPrice, maxPrice, page);
            model.addAttribute("products", pageResult.getData());
            model.addAttribute("pageResult", pageResult);
            model.addAttribute("pageNum", page);
            model.addAttribute("total", pageResult.getTotal());
            model.addAttribute("minPrice", minPrice);
            model.addAttribute("maxPrice", maxPrice);
        } else {
            // 默认：所有上架商品
            List<Product> products = productService.findAll();
            model.addAttribute("products", products);
        }

        return "product/list";
    }

    // ===================== 商品详情 =====================

    /** GET /product/detail/{id} -> 根据ID展示商品详情 */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Product product = productService.findById(id);
        if (product == null) {
            model.addAttribute("error", "商品不存在");
            return "common/error";
        }
        model.addAttribute("product", product);
        return "product/detail";
    }

    // ===================== 单独搜索接口（文档要求） =====================

    /** GET /product/search -> 关键词搜索（复用 list 逻辑） */
    @GetMapping("/search")
    public String search(@RequestParam String keyword,
                         @RequestParam(defaultValue = "1") int page,
                         Model model) {
        return list(keyword, null, null, page, model);
    }

    /** GET /product/price -> 价格区间筛选（复用 list 逻辑） */
    @GetMapping("/price")
    public String filterByPrice(@RequestParam BigDecimal minPrice,
                                @RequestParam BigDecimal maxPrice,
                                @RequestParam(defaultValue = "1") int page,
                                Model model) {
        return list(null, minPrice, maxPrice, page, model);
    }
}
