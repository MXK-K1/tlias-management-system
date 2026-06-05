package com.tlias.exception;

import com.tlias.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler()
    public Result handleException(Exception e) {
        log.info("服务器异常：{}", e);
        return Result.error("服务器异常");
    }

    @ExceptionHandler()
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.info("数据重复异常：{}", e);
        String message = e.getMessage();
        int i = message.lastIndexOf("Duplicate entry");
        String errorMsg = message.substring(i);
        String[] arr = errorMsg.split(" ");
        return Result.error(arr[2]+"已存在");
    }

    @ExceptionHandler()
    public Result handleDeptHasEmployeesException(DeptHasEmployeesException e) {
        log.info("部门有员工，不能删除：{}", e);
        return Result.error(e.getMessage());
    }

    @ExceptionHandler()
    public Result handleLoginException(LoginException e) {
        log.info("登录异常：{}", e);
        return Result.error(e.getMessage());
    }
}
