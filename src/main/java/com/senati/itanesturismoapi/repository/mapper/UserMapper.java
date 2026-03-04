package com.senati.itanesturismoapi.repository.mapper;

import org.apache.ibatis.annotations.Select;

import com.senati.itanesturismoapi.model.User;

public interface UserMapper {

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);
    
    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Integer id);
}
