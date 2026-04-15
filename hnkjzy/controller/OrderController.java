package com.hnkjzy.controller;

import com.hnkjzy.config.Cart;
import com.hnkjzy.entity.Order;
import com.hnkjzy.entity.User;
import com.hnkjzy.exception.BusinessException;
import com.hnkjzy.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单控制器
 * 处理确认订单、提交订单、我的订单列表
 */
@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // ===================== 确认订单页面 =====================

    /** GET /order/confirm -> 显示确认订单页面，展示购物车商品 */
    @GetMapping("/confirm")
    public String confirm(HttpSession session, Model model) {
        // 未登录跳转到登录页
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            model.addAttribute("error", "购物车为空，请先选购商品");
            return "redirect:/product/list";
        }
        model.addAttribute("cart", cart);
        return "order/confirm";
    }

    // ===================== 提交订单 =====================

    /** POST /order/submit -> 提交订单，执行下单逻辑（事务） */
    @PostMapping("/submit")
    public String submit(HttpSession session, Model model) {
        // 未登录跳转到登录页
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }

        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            return "redirect:/product/list";
        }

        try {
            String orderNo = orderService.submitOrder(loginUser.getId(), cart);
            // 下单成功：清空购物车
            session.removeAttribute("cart");
            model.addAttribute("success", "下单成功！订单号：" + orderNo);
            return "order/success";
        } catch (BusinessException e) {
            // 业务异常（余额不足/库存不足）：回显错误，返回确认页
            model.addAttribute("error", e.getMessage());
            model.addAttribute("cart", cart);
            return "order/confirm";
        }
    }

    // ===================== 我的订单列表 =====================

    /** GET /order/list -> 我的订单列表 */
    @GetMapping("/list")
    public String list(HttpSession session, Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }
        List<Order> orders = orderService.findByUserId(loginUser.getId());
        model.addAttribute("orders", orders);
        return "order/list";
    }
}
