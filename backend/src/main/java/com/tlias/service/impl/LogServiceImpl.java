package com.tlias.service.impl;

import com.tlias.anno.OperationLog;
import com.tlias.mapper.OperateLogMapper;
import com.tlias.pojo.LogPageQueryParam;
import com.tlias.pojo.OperateLog;
import com.tlias.pojo.PageResult;
import com.tlias.service.LogService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {
    @Autowired
    OperateLogMapper logMapper;

    @Override
    public PageResult page(LogPageQueryParam logPageQueryParam) {
        PageHelper.startPage(logPageQueryParam.getPage(),logPageQueryParam.getPageSize());
        List<OperateLog> logList = logMapper.page(logPageQueryParam);
        Page<OperateLog> logPage = (Page<OperateLog>) logList;
        return new PageResult(logPage.getTotal(),logPage.getResult());
    }
}
