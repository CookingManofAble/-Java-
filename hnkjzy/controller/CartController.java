package com.hnkjzy.controller;

import com.hnkjzy.config.Cart;
import com.hnkjzy.entity.CartItem;
import com.hnkjzy.entity.Product;
import com.hnkjzy.entity.User;
import com.hnkjzy.service.ProductService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 购物车控制器
 * 购物车存放在 Session 中，使用 Cart 对象管理
 */
@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private ProductService productService;

    // ===================== 查看购物车 =====================

    /** GET /cart/list -> 显示购物车 */
    @GetMapping("/list")
    public String list(HttpSession session, Model model) {
        Cart cart = getOrCreateCart(session);
        model.addAttribute("cart", cart);
        return "cart/cart";
    }

    // ===================== 加入购物车 =====================

    /**
     * POST /cart/add -> 将商品加入购物车（Ajax）
     * 参数：productId, quantity
     */
    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> add(@RequestParam Integer productId,
                                   @RequestParam(defaultValue = "1") Integer quantity,
                                   HttpSession session) {
        Map<String, Object> result = new HashMap<>();

        // 检查是否登录
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            result.put("success", false);
            result.put("message", "请先登录");
            return result;
        }

        // 查询商品
        Product product = productService.findById(productId);
        if (product == null || product.getStatus() != 1) {
            result.put("success", false);
            result.put("message", "商品不存在或已下架");
            return result;
        }

        // 加入购物车
        Cart cart = getOrCreateCart(session);
        CartItem item = new CartItem(productId, product.getName(), product.getPrice(), quantity);
        cart.addItem(item);
        session.setAttribute("cart", cart);

        result.put("success", true);
        result.put("cartCount", cart.getItemCount());
        return result;
    }

    // ===================== 修改数量 =====================

    /**
     * POST /cart/update -> 修改商品购买数量（Ajax）
     * 参数：productId, quantity
     */
    @PostMapping("/update")
    @ResponseBody
    public Map<String, Object> update(@RequestParam Integer productId,
                                      @RequestParam Integer quantity,
                                      HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        Cart cart = getOrCreateCart(session);
        cart.updateItem(productId, quantity);
        session.setAttribute("cart", cart);
        result.put("success", true);
        result.put("cartCount", cart.getItemCount());
        result.put("totalPrice", cart.getTotalPrice());
        return result;
    }

    // ===================== 删除商品 =====================

    /**
     * POST /cart/remove -> 从购物车移除商品（Ajax）
     * 参数：productId
     */
    @PostMapping("/remove")
    @ResponseBody
    public Map<String, Object> remove(@RequestParam Integer productId,
                                      HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        Cart cart = getOrCreateCart(session);
        cart.removeItem(productId);
        session.setAttribute("cart", cart);
        result.put("success", true);
        result.put("cartCount", cart.getItemCount());
        return result;
    }

    // ===================== 辅助方法 =====================

    /** 获取或创建购物车 */
    private Cart getOrCreateCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }
        return cart;
    }
}
