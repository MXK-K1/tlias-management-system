package com.tlias.service;

import com.tlias.pojo.Dept;

import java.util.List;

/**
 * ClassName:DeptSerivce
 * Package: com.tlias.service
 * DescriptIOn:
 *
 * @Author MAX-K
 * @Create 2025/6/7 18:51
 * @Version 1.0
 */
public interface DeptSerivce {
    List<Dept> findAll();

    void deleteById(Integer id);

    void add(Dept dept);

    Dept findDeptById(Integer id);

    void update(Dept dept);
}
