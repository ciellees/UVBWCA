package com.seer.server.dc.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.seer.server.dc.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @Author lijiao
 * @Date 2026-11-29 02:00
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("SELECT * FROM t_user WHERE userAge > #{userAge}")
    List<User> selectUsersOlderThan(@Param("userAge") Integer userAge);
}
