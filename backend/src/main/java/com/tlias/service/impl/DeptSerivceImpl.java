package com.tlias.service.impl;

import com.tlias.exception.DeptHasEmployeesException;
import com.tlias.mapper.DeptMapper;
import com.tlias.mapper.EmpMapper;
import com.tlias.pojo.Dept;
import com.tlias.service.DeptSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * ClassName:DeptSerivceImpl
 * Package: com.tlias.service.impl
 * DescriptIOn:
 *
 * @Author MAX-K
 * @Create 2025/6/7 18:54
 * @Version 1.0
 */
@Service
public class DeptSerivceImpl implements DeptSerivce {
    @Autowired
    private DeptMapper deptMapper;

    @Autowired
    private EmpMapper empMapper;

    @Override
    public List<Dept> findAll() {
        return deptMapper.findAll();
    }

    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void deleteById(Integer id) {
        Integer count =empMapper.countDeptNumById(id);
        if (count>0){
            throw new DeptHasEmployeesException("部门下有员工，不能删除");
        }
        else {
            deptMapper.deleteById(id);
        }
    }

    @Override
    public void add(Dept dept) {
        dept.setCreateTime(LocalDateTime.now());
        dept.setUpdateTime(LocalDateTime.now());
        deptMapper.add(dept);
    }

    @Override
    public Dept  findDeptById(Integer id) {
        return deptMapper.findDeptById(id);
    }

    @Override
    public void update(Dept dept) {
        dept.setUpdateTime(LocalDateTime.now()  );
        deptMapper.update(dept);
    }
}
