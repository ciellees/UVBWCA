package com.seer.server.sys.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;

// 这里表示要提供一个接口出去给别的服务使用，访问的服务地址是
// http://localhost:35301/api/v1/front/feign/xx/list
// name：服务名，配合注册中心使用时是服务发现名；不接注册中心时随便填。
// url：直接指定目标服务地址，适合调用第三方接口或本地调试。
// @FeignClient(
//         name = "front",
//         url = "http://localhost:35301/api/v1/front",
//         path = "/feign/xx"
// )
@Component
@FeignClient(value = "seer-sys-server", path = "/seer-sys", contextId = "sysAppFeign")
public interface SysAppFeign {
    @GetMapping("/call")
    String call();
}
