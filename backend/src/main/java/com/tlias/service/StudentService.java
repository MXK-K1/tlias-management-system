package com.tlias.service;

import com.tlias.pojo.PageResult;
import com.tlias.pojo.Student;
import com.tlias.pojo.StudentPageQueryParam;

import java.util.List;

public interface StudentService {
    PageResult page(StudentPageQueryParam studentPageQueryParam);

    void save(Student student);

    Student getById(Integer id);

    void update(Student student);

    void delete(List<Integer> ids);

    void violation(Integer id, Integer score);
}
