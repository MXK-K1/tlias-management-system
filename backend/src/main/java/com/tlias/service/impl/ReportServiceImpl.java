package com.tlias.service.impl;

import com.tlias.mapper.EmpMapper;
import com.tlias.mapper.StudentMapper;
import com.tlias.pojo.JobOption;
import com.tlias.pojo.StudentCountOption;
import com.tlias.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public JobOption getEmpJobData() {

        List<Map<String, Object>>  list = empMapper.countEmpJobData();

        List<Object> jobList = list.stream().map(dataMap -> dataMap.get("pos")).collect(Collectors.toList());
        List<Object> dataList = list.stream().map(dataMap -> dataMap.get("num")).collect(Collectors.toList());

        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        List<Map<String, Object>> list = empMapper.countEmpGenderData();
        return list;
    }

    @Override
    public StudentCountOption getStudentCountData() {
        List<Map<String, Object>> list = studentMapper.countStudentClazzData();

        List<String> clazzList = list.stream().map(dataMap -> dataMap.get("clazz_name").toString()).collect(Collectors.toList());
        List<Integer> dataList = list.stream().map(dataMap -> Integer.parseInt(dataMap.get("num").toString())).collect(Collectors.toList());

        return new StudentCountOption(clazzList, dataList);
    }

    @Override
    public List<Map<String, Object>> countStudentDegreeData() {
        return studentMapper.countStudentDegreeData();
    }
}
