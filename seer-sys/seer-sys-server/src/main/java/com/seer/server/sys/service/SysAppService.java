package com.seer.server.sys.service;

import org.springframework.stereotype.Service;

@Service
public class SysAppService {
    public String call() {
        System.out.println("I am sys controller----do something");
        return "success";
    }
}