package com.chaozhang.security.entity.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.chaozhang.security.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.Optional;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
