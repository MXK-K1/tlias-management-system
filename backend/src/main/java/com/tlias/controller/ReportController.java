package com.tlias.controller;

import com.tlias.pojo.JobOption;
import com.tlias.pojo.Result;
import com.tlias.pojo.StudentCountOption;
import com.tlias.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/report")
public class ReportController {
    @Autowired
    private ReportService reportService;
    /**
     * 统计员工职位信息
     */
    @GetMapping("/empJobData")
    public Result getEmpJobData(){
        log.info("统计员工职位信息");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData(){
        log.info("统计员工性别信息");
        List<Map<String, Object>> genderOption = reportService.getEmpGenderData();
        return Result.success(genderOption);
    }

    @GetMapping("/studentCountData")
    public Result getStudentCountData(){
        log.info("统计各班级学员人数");
        StudentCountOption studentCountData = reportService.getStudentCountData();
        return Result.success(studentCountData);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData(){
        log.info("统计各学历学员人数");
        List<Map<String, Object>> studentDegreeData = reportService.countStudentDegreeData();
        return Result.success(studentDegreeData);
    }
}
