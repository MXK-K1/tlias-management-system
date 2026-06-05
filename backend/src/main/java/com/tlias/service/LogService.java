package com.tlias.service;

import com.tlias.pojo.LogPageQueryParam;
import com.tlias.pojo.PageResult;

public interface LogService {
    PageResult page(LogPageQueryParam logPageQueryParam);
}
