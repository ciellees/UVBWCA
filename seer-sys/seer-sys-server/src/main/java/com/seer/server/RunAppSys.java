package com.seer.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients // 开启OpenFeign客户端扫描，支持调用feign接口
// @MapperScan({"com.seer.server.**.mapper","com.seer.server.**.service"})
@SpringBootApplication
public class RunAppSys {
    public static void main(String[] args) {
        SpringApplication.run(RunAppSys.class, args);
    }
}