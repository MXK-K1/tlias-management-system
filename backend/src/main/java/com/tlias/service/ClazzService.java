package com.tlias.service;

import com.tlias.pojo.Clazz;
import com.tlias.pojo.ClazzPageQueryParam;
import com.tlias.pojo.PageResult;

import java.util.List;

public interface ClazzService {
    PageResult page(ClazzPageQueryParam clazzPageQueryParam);

    void save(Clazz clazz);

    Clazz get(Integer id);

    void update(Clazz clazz);

    void deleteByIds(Integer id);

    List<Clazz> listAll();
}
