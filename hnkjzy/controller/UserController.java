package com.hnkjzy.controller;

import com.hnkjzy.entity.User;
import com.hnkjzy.exception.BusinessException;
import com.hnkjzy.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户控制器
 * 处理登录、注册、个人中心、退出、头像上传
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ===================== 登录 =====================

    /** GET /user/login -> 返回登录页面 */
    @GetMapping("/login")
    public String loginPage() {
        return "user/login";
    }

    /** POST /user/login -> 处理登录 */
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userService.login(username, password);
        if (user == null) {
            model.addAttribute("error", "用户名或密码错误");
            return "user/login";
        }
        // 登录成功：将用户信息存入 Session
        session.setAttribute("loginUser", user);
        return "redirect:/product/list";
    }

    // ===================== 注册 =====================

    /** GET /user/register -> 返回注册页面 */
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "user/register";
    }

    /** POST /user/register -> 处理注册（含数据校验） */
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user,
                           BindingResult bindingResult,
                           Model model) {
        // 数据验证失败
        if (bindingResult.hasErrors()) {
            String errorMsg = bindingResult.getFieldErrors().stream()
                    .map(e -> e.getDefaultMessage())
                    .findFirst()
                    .orElse("输入数据有误");
            model.addAttribute("error", errorMsg);
            return "user/register";
        }
        try {
            userService.register(user);
            return "redirect:/user/login";
        } catch (BusinessException e) {
            model.addAttribute("error", e.getMessage());
            return "user/register";
        }
    }

    // ===================== 个人中心 =====================

    /** GET /user/center -> 个人中心（需登录） */
    @GetMapping("/center")
    public String center(HttpSession session, Model model) {
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            return "redirect:/user/login";
        }
        // 刷新用户信息（防止头像等信息过期）
        User user = userService.findById(loginUser.getId());
        model.addAttribute("user", user);
        return "user/center";
    }

    // ===================== 退出 =====================

    /** GET /user/logout -> 退出登录 */
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/product/list";
    }

    // ===================== 头像上传 =====================

    /**
     * POST /user/avatar -> 上传头像（Ajax 调用）
     * 上传目录：webapp/uploads/
     */
    @PostMapping("/avatar")
    @ResponseBody
    public Map<String, Object> uploadAvatar(
            @RequestParam("file") MultipartFile file,
            HttpSession session) {
        Map<String, Object> result = new HashMap<>();
        User loginUser = (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            result.put("success", false);
            result.put("message", "请先登录");
            return result;
        }

        if (file.isEmpty()) {
            result.put("success", false);
            result.put("message", "请选择文件");
            return result;
        }

        // 校验文件格式
        String originalName = file.getOriginalFilename();
        String ext = originalName == null ? "" : originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
        if (!ext.equals("jpg") && !ext.equals("png") && !ext.equals("gif") && !ext.equals("jpeg")) {
            result.put("success", false);
            result.put("message", "只支持 jpg、png、gif 格式");
            return result;
        }

        // 校验文件大小（2MB）
        if (file.getSize() > 2 * 1024 * 1024) {
            result.put("success", false);
            result.put("message", "文件大小不能超过 2MB");
            return result;
        }

        try {
            // 保存到 uploads 目录
            String uploadDir = session.getServletContext().getRealPath("/uploads/");
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            // 文件名规则：yyyyMMddHHmmss_原文件名
            String newFileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + originalName;
            File dest = new File(uploadDir + newFileName);
            file.transferTo(dest);

            String avatarPath = "/uploads/" + newFileName;
            userService.updateAvatar(loginUser.getId(), avatarPath);

            // 更新 Session 中的用户头像
            loginUser.setAvatar(avatarPath);
            session.setAttribute("loginUser", loginUser);

            result.put("success", true);
            result.put("avatarPath", avatarPath);
        } catch (IOException e) {
            result.put("success", false);
            result.put("message", "上传失败：" + e.getMessage());
        }
        return result;
    }
}
