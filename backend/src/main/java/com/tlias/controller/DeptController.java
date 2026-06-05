package com.tlias.controller;

import com.tlias.anno.OperationLog;
import com.tlias.pojo.Dept;
import com.tlias.pojo.Result;
import com.tlias.service.DeptSerivce;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * ClassName:DeptController
 * Package: com.tlias.controller
 * DescriptIOn:
 *
 * @Author MAX-K
 * @Create 2025/6/7 18:34
 * @Version 1.0
 */
@Slf4j
@RestController
public class DeptController {
    @Autowired
    private DeptSerivce deptSerivce;

    //查询所有部门数据
//    @RequestMapping(value ="/depts" , method = RequestMethod.GET)
    @GetMapping("/depts")
    public Result list(){
//        System.out.println("查询全部门数据");
        log.info("查询全部门数据");
        List<Dept> deptList=deptSerivce.findAll();
        return Result.success(deptList);
    }

//删除部门方式一
//    @DeleteMapping("/depts")
//    public Result delete(HttpServletRequest request){
//        String idStr =  request.getParameter("id");
//        Integer id = Integer.parseInt(idStr);
//        System.out.println("删除部门"+id);
//        return Result.success();
//    }

//删除部门方式二
//    @DeleteMapping("/depts")
//    public Result delete(@RequestParam("id") Integer id){
//        System.out.println("删除部门"+id);
//        return Result.success();
//    }

//删除部门方式三
    @OperationLog
    @DeleteMapping("/depts")
    public Result delete(Integer id){
//        System.out.println("删除部门"+id);
        log.info("删除部门{}", id);
        deptSerivce.deleteById(id);
        return Result.success();
    }

//新增部门
    @OperationLog
    @PostMapping("/depts")
    public Result add(@RequestBody Dept dept){
//        System.out.println("新增部门"+dept);
        log.info("新增部门{}", dept);
        deptSerivce.add(dept);
        return Result.success();
    }

    //根据ID查询部门
    @GetMapping("/depts/{id}")
    public Result findDeptById(@PathVariable Integer id){
//        System.out.println("根据ID查询部门"+id);
        log.info("根据ID查询部门{}", id);
        Dept dept = deptSerivce.findDeptById(id);
        return Result.success(dept);
    }

    //修改部门
    @OperationLog
    @PutMapping("/depts")
    public Result update(@RequestBody Dept dept){
//        System.out.println("修改部门"+dept);
        log.info("修改部门{}", dept);
        deptSerivce.update(dept);
        return Result.success();
    }
}
