package com.tlias.controller;

import com.tlias.pojo.LogPageQueryParam;
import com.tlias.pojo.PageResult;
import com.tlias.pojo.Result;
import com.tlias.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
@Slf4j
public class LogController {
    @Autowired
    LogService logService;

    @GetMapping("/page")
    public Result list(LogPageQueryParam logPageQueryParam) {
        log.info("日志列表controller开始运行");
        PageResult pageResult =logService.page(logPageQueryParam);
        return Result.success(pageResult);
    }
}
