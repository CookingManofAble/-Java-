package com.hnkjzy.exception;

/**
 * 业务异常类
 * 用于业务逻辑中主动抛出可预期的异常，如余额不足、库存不足等
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
