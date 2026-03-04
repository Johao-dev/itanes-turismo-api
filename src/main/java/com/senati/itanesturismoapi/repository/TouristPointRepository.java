package com.senati.itanesturismoapi.repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.google.inject.Inject;
import com.senati.itanesturismoapi.model.dto.TouristPointResponse;
import com.senati.itanesturismoapi.repository.mapper.TouristPointMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class TouristPointRepository {

    private final SqlSessionFactory sqlSessionFactory;

    public List<TouristPointResponse> findAll() {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            TouristPointMapper mapper = session.getMapper(TouristPointMapper.class);
            return mapper.findAll();
        }
    }

    public TouristPointResponse findById(Integer id) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            TouristPointMapper mapper = session.getMapper(TouristPointMapper.class);
            return mapper.findById(id);
        }
    }
}
