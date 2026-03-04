package com.senati.itanesturismoapi.repository;

import com.google.inject.Inject;
import com.senati.itanesturismoapi.model.User;
import com.senati.itanesturismoapi.repository.mapper.UserMapper;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class UserRepository {

    private final SqlSessionFactory sqlSessionFactory;

    public User findByUsername(String username) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.findByUsername(username);
        }
    }

    public User findById(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            UserMapper mapper = session.getMapper(UserMapper.class);
            return mapper.findById(id);
        }
    }
}
