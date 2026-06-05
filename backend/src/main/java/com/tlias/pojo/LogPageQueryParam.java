package com.tlias.pojo;

import lombok.Data;

@Data
public class LogPageQueryParam {
    private Integer page=1;
    private Integer pageSize=10;
}
