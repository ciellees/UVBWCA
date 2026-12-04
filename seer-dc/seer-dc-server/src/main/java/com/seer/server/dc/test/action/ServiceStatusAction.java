package com.seer.server.dc.test.action;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author lijiao
 * @Date 2026-11-27 23:10
 */
@Slf4j
@RestController
@RequestMapping
public class ServiceStatusAction {
    // 能否读到yml配置的环境变量
    @Value("${spring.profiles.active:未配置}")
    private String env;

    @GetMapping("/dc/health")
    public String health() {
        // 只在控制台打印
        System.out.println("env = " + env);
        // 控制台和日志文件都打印
        log.info("env = {}", env);
        return "【dc】服务运行正常";
    }
}