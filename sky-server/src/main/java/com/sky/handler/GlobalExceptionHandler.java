package com.sky.handler;

import com.sky.constant.MessageConstant;
import com.sky.exception.BaseException;
import com.sky.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * 全局异常处理器，处理项目中抛出的业务异常
 * 使用@RestControllerAdvice注解声明这是一个全局异常处理器
 * @Slf4j注解用于日志记录
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     * @param ex 业务异常对象
     * @return 返回一个Result对象，包含错误信息
     */
    @ExceptionHandler
    public Result exceptionHandler(BaseException ex){
        log.error("异常信息：{}", ex.getMessage()); // 记录异常日志
        return Result.error(ex.getMessage()); // 返回错误信息
    }

    /**
     * 捕获SQLIntegrityConstraintViolationException异常（用户名已存在）
     * @param ex SQL约束违反异常对象
     * @return 返回一个Result对象，包含错误信息
     */
    @ExceptionHandler
    public Result exceptionHandler(SQLIntegrityConstraintViolationException ex){
        //Duplicate entry 'zhangsan' for key 'employee.idx_username'
        //获取报错信息
        String message = ex.getMessage();
        //判断报错信息中是否包含"Duplicate entry"关键字
        if (message.contains("Duplicate entry")) {
            //获取报错信息中的用户名
            //用空格划分
            String[] split = message.split(" ");
            String username = split[2];
            return Result.error(username + MessageConstant.ALREADY_EXIST);
        }else {
            return Result.error(MessageConstant.UNKNOWN_ERROR);
        }

    }

}
