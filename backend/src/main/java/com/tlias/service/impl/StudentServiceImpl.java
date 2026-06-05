package com.tlias.service.impl;

import com.tlias.mapper.StudentMapper;
import com.tlias.pojo.PageResult;
import com.tlias.pojo.Student;
import com.tlias.pojo.StudentPageQueryParam;
import com.tlias.service.StudentService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    @Override
    public PageResult page(StudentPageQueryParam studentPageQueryParam) {
        PageHelper.startPage(studentPageQueryParam.getPage(),studentPageQueryParam.getPageSize());

        List<Student> rows = studentMapper.list(studentPageQueryParam);
        Page<Student> rowPageResult = (Page< Student >) rows;

        return new PageResult<Student>(rowPageResult.getTotal(),rowPageResult.getResult());
    }

    @Override
    public void save(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
//        student.setViolationCount(0);
//        student.setViolationScore(0);

        studentMapper.insert(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateById(student);
    }

    @Override
    public void delete(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public void violation(Integer id, Integer score) {
        studentMapper.updateViolation(id,score);
    }
}
