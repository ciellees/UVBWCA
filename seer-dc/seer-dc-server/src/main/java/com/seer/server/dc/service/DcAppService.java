package com.seer.server.dc.service;

import com.seer.server.dc.entity.User;
import com.seer.server.dc.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class DcAppService {
    @Autowired
    private UserMapper userMapper;

    public String call() {
        System.out.println("I am dc controller----do something");

        List<User> list = userMapper.selectUsersOlderThan(18);
        log.info("list : {}", list.toString());

        User user = userMapper.selectById(1);
        log.info("user : {}", user.toString());

        List<User> list1 = userMapper.selectList(null);
        log.info("list1 : {}", list1.toString());

        return "success";
    }
}