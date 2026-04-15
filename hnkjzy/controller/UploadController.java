package com.hnkjzy.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 文件上传控制器
 * 实现商品图片上传功能
 */
@Controller
@RequestMapping("/upload")
public class UploadController {

    /** 支持的图片格式 */
    private static final String[] ALLOWED_EXT = {"jpg", "jpeg", "png", "gif"};

    // ===================== 上传页面 =====================

    /** GET /upload/page -> 显示上传表单 */
    @GetMapping("/page")
    public String uploadPage() {
        return "upload/upload";
    }

    // ===================== 上传图片 =====================

    /**
     * POST /upload/image -> 接收图片并保存
     * 文件名规则：yyyyMMddHHmmss_原文件名
     * 上传目录：webapp/uploads/
     */
    @PostMapping("/image")
    public String uploadImage(@RequestParam("file") MultipartFile file,
                              HttpSession session,
                              Model model) {
        if (file.isEmpty()) {
            model.addAttribute("error", "请选择文件");
            return "upload/upload";
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null || originalName.isEmpty()) {
            model.addAttribute("error", "文件名不合法");
            return "upload/upload";
        }

        // 校验格式
        String ext = originalName.substring(originalName.lastIndexOf('.') + 1).toLowerCase();
        boolean allowed = false;
        for (String e : ALLOWED_EXT) {
            if (e.equals(ext)) { allowed = true; break; }
        }
        if (!allowed) {
            model.addAttribute("error", "只支持 jpg、png、gif 格式");
            return "upload/upload";
        }

        // 校验大小（2MB）
        if (file.getSize() > 2 * 1024 * 1024) {
            model.addAttribute("error", "文件大小不能超过 2MB");
            return "upload/upload";
        }

        try {
            // 保存文件
            String uploadDir = session.getServletContext().getRealPath("/uploads/");
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String newFileName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_" + originalName;
            File dest = new File(uploadDir + newFileName);
            file.transferTo(dest);

            String filePath = "/uploads/" + newFileName;
            model.addAttribute("success", "上传成功！");
            model.addAttribute("filePath", filePath);
        } catch (IOException e) {
            model.addAttribute("error", "上传失败：" + e.getMessage());
            return "upload/upload";
        }

        return "upload/upload";
    }
}
