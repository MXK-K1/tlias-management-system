package com.tlias.controller;

import com.tlias.pojo.Emp;
import com.tlias.pojo.EmpQueryParam;
import com.tlias.pojo.PageResult;
import com.tlias.pojo.Result;
import com.tlias.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Slf4j
//@Slf4j是lombok提供的一个注解，用于在类中添加日志对象
@RestController
@RequestMapping("/emps")
public class EmpController {
    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpQueryParam  empQueryParam){
        log.info("员工查询，参数：{}",empQueryParam);
        PageResult pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    @PostMapping
    public Result save(@RequestBody Emp emp){
        log.info("员工插入，参数：{}",emp);
        empService.save(emp);
        return Result.success();
    }
//    /**
//     * 员工删除-方式一
//     */
//    @DeleteMapping("/{id}")
//    public Result delete(Integer[] ids){
//        log.info("员工删除，参数：{}", Arrays.toString(ids));
//        empService.delete(ids);
//        return Result.success();
//    }
    /**
     * 员工删除-方式二
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("员工删除，参数：{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询员工，参数：{}",id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    @PutMapping
    public Result update(@RequestBody Emp emp){
        log.info("员工修改，参数：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    @GetMapping("/list")
    public Result list(){
        log.info("查询所有员工");
        List<Emp> list = empService.listAll();
        return Result.success(list);
    }

}
