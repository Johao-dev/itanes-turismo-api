package com.senati.itanesturismoapi.repository;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.google.inject.Inject;
import com.senati.itanesturismoapi.model.dto.TouristPointResponse;
import com.senati.itanesturismoapi.repository.mapper.FavoriteMapper;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor(onConstructor = @__(@Inject))
public class FavoriteRepository {

    private final SqlSessionFactory sqlSessionFactory;

    public boolean addFavorite(Integer userId, Integer touristPointId) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            FavoriteMapper mapper = session.getMapper(FavoriteMapper.class);
            int rowsAffected = mapper.addFavorite(userId, touristPointId);
            session.commit();

            return rowsAffected > 0;
        }
    }

    public boolean removeFavorite(Integer userId, Integer touristPointId) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            FavoriteMapper mapper = session.getMapper(FavoriteMapper.class);
            int rowsAffected = mapper.removeFavorite(userId, touristPointId);
            session.commit();

            return rowsAffected > 0;
        }
    }
    
    public List<TouristPointResponse> findFavoritesByUserId(Integer userId) {
        try (SqlSession session = sqlSessionFactory.openSession()) {
            FavoriteMapper mapper = session.getMapper(FavoriteMapper.class);
            return mapper.findFavoritesByUserId(userId);
        }
    }
}
