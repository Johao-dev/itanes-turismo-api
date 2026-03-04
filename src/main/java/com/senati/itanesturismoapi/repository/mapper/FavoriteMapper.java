package com.senati.itanesturismoapi.repository.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.senati.itanesturismoapi.model.dto.TouristPointResponse;

public interface FavoriteMapper {

    @Insert("INSERT IGNORE INTO favorites (user_id, tourist_point_id) VALUES (#{userId}, #{touristPointId})")
    int addFavorite(@Param("userId") Integer userId, @Param("touristPointId") Integer touristPointId);
    
    @Delete("DELETE FROM favorites WHERE user_id = #{userId} AND tourist_point_id = #{touristPointId}")
    int removeFavorite(@Param("userId") Integer userId, @Param("touristPointId") Integer touristPointId);

    @Select("""
        SELECT tp.id, tp.name, tp.description, tp.photo_url as photoUrl, 
               tp.latitude, tp.longitude, tp.address, c.name as category 
        FROM favorites f
        JOIN tourist_points tp ON f.tourist_point_id = tp.id
        JOIN categories c ON tp.category_id = c.id
        WHERE f.user_id = #{userId}
    """)
    List<TouristPointResponse> findFavoritesByUserId(Integer userId);
}
