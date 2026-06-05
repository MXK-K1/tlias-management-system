package com.tlias.service.impl;

import com.tlias.mapper.ClazzMapper;
import com.tlias.pojo.Clazz;
import com.tlias.pojo.ClazzPageQueryParam;
import com.tlias.pojo.PageResult;
import com.tlias.service.ClazzService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult page(ClazzPageQueryParam clazzPageQueryParam) {
        PageHelper.startPage(clazzPageQueryParam.getPage(),clazzPageQueryParam.getPageSize());

        List<Clazz> rows = clazzMapper.list(clazzPageQueryParam);
//        <!--         根据当前时间判断当前班是否处于开课阶段：状态 （未开班、已开班、已结课）-->
        for (Clazz clazz : rows) {
            if (clazz.getBeginDate().isBefore(LocalDate.now()) && clazz.getEndDate().isAfter(LocalDate.now())) {
                clazz.setStatus("已开班");
            } else if (clazz.getBeginDate().isAfter(LocalDate.now())) {
                clazz.setStatus("未开班");
            } else {
                clazz.setStatus("已结课");
            }
        }

        Page<Clazz> rowPageResult = (Page< Clazz >) rows;

        return new PageResult<Clazz>(rowPageResult.getTotal(),rowPageResult.getResult());
    }

    @Override
    public void save(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    @Override
    public Clazz get(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void update(Clazz clazz) {
        clazzMapper.update(clazz);
    }

    @Override
    public void deleteByIds(Integer id) {
        clazzMapper.deleteByIds(id);
    }

    @Override
    public List<Clazz> listAll() {
        List<Clazz> list = clazzMapper.listAll();
        return list;
    }
}
