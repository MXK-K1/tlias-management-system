package com.tlias.utils;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "aliyun.oss")
@Data
@Component
public class AliyunOSSProperities {

    private String endpoint;

    private String bucketName;

    private String region;
}
