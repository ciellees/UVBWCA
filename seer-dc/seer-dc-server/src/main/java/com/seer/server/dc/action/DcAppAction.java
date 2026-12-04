package com.seer.server.dc.action;

import com.seer.server.dc.service.DcAppService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DcAppAction {

    private DcAppService dcAppService;

    @GetMapping("/seer-dc/call")
    public String call() {
        System.out.println("I am dc action");
        return dcAppService.call();
    }
}
