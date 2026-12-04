package com.seer.server.sys.action;

import com.seer.server.sys.service.SysAppService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class SysAppAction {

    private SysAppService sysAppService;

    @GetMapping("/seer-sys/call")
    public String call() {
        System.out.println("I am sys action");
        return sysAppService.call();
    }
}
