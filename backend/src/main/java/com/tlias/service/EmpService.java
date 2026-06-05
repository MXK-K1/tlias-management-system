package com.tlias.service;

import com.tlias.pojo.Emp;
import com.tlias.pojo.EmpQueryParam;
import com.tlias.pojo.LoginInfo;
import com.tlias.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {
    PageResult page(EmpQueryParam  empQueryParam);

    void save(Emp emp);

    /**
     * 批量删除员工信息
     */
    void delete(List<Integer> ids);


    Emp getInfo(Integer id);

    void update(Emp emp);

    List<Emp> listAll();

    LoginInfo login(Emp emp);
}
