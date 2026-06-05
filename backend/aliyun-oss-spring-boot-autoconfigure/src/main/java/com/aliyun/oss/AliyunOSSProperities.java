package com.aliyun.oss;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "aliyun.oss")
@Component
public class AliyunOSSProperities {

    private String endpoint;

    private String bucketName;

    private String region;

    // 无参构造方法（必要，尤其是框架自动注入时）
    public AliyunOSSProperities() {
    }

    // 全参构造方法（方便手动创建对象时初始化所有属性）
    public AliyunOSSProperities(String endpoint, String bucketName, String region) {
        this.endpoint = endpoint;
        this.bucketName = bucketName;
        this.region = region;
    }

    // Getter和Setter方法（用于访问和修改属性）
    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getBucketName() {
        return bucketName;
    }

    public void setBucketName(String bucketName) {
        this.bucketName = bucketName;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}
