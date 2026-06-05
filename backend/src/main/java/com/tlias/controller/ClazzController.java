package com.tlias.controller;

import com.tlias.pojo.Clazz;
import com.tlias.pojo.ClazzPageQueryParam;
import com.tlias.pojo.PageResult;
import com.tlias.pojo.Result;
import com.tlias.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("/clazzs")
public class ClazzController {
    @Autowired
    private ClazzService clazzService;
    @GetMapping
    public Result Page(ClazzPageQueryParam clazzPageQueryParam) {
        log.info("条件分页查询列表");
        PageResult<Clazz> pageResult = clazzService.page(clazzPageQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Clazz clazz) {
        log.info("保存");
        clazzService.save(clazz);
        return Result.success();
    }

    @GetMapping("{id}")
    public Result get(@PathVariable Integer id) {
        log.info("查询");
        Clazz clazz = clazzService.get(id);
        return Result.success(clazz);
    }

    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改");
        clazzService.update(clazz);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除");
        clazzService.deleteByIds(id);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list() {
        log.info("查询所有班级");
        return Result.success(clazzService.listAll());
    }


}
