package com.hnkjzy.exception;

import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;

/**
 * 全局异常处理器
 * 统一处理：参数验证异常、业务异常、未登录异常
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理数据绑定/校验异常（@Valid 触发）
     */
    @ExceptionHandler(BindException.class)
    public ModelAndView handleBindException(BindException ex) {
        StringBuilder sb = new StringBuilder();
        for (FieldError error : ex.getFieldErrors()) {
            sb.append(error.getDefaultMessage()).append("；");
        }
        ModelAndView mav = new ModelAndView("common/error");
        mav.addObject("error", sb.toString());
        return mav;
    }

    /**
     * 处理业务异常（余额不足、库存不足等）
     */
    @ExceptionHandler(BusinessException.class)
    public ModelAndView handleBusinessException(BusinessException ex) {
        ModelAndView mav = new ModelAndView("common/error");
        mav.addObject("error", ex.getMessage());
        return mav;
    }

    /**
     * 处理所有其他运行时异常（兜底）
     */
    @ExceptionHandler(Exception.class)
    public ModelAndView handleException(Exception ex) {
        ModelAndView mav = new ModelAndView("common/error");
        mav.addObject("error", "系统错误：" + ex.getMessage());
        return mav;
    }
}
