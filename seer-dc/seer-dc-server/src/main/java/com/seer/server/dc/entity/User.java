package com.seer.server.dc.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.sql.Date;

/**
 * 数据库表对应的实体类
 * 驼峰映射‌默认开启，例如user_name会自动映射到userName，不用手动配
 */
@Data
@TableName("t_user")
public class User {
    @TableId(type = IdType.AUTO)
    private String userId;

    private String userName;

    private Integer userAge;

    private String userPhone;

    private Date createTime;
}