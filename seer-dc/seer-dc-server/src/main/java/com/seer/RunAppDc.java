package com.seer;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients // 开启OpenFeign客户端扫描，支持调用feign接口
@MapperScan
@SpringBootApplication
public class RunAppDc {
    public static void main(String[] args) {
        SpringApplication.run(RunAppDc.class, args);
    }
}