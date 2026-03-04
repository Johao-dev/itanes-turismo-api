package com.senati.itanesturismoapi.repository.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Select;

import com.senati.itanesturismoapi.model.dto.TouristPointResponse;

public interface TouristPointMapper {

    @Select("""
        SELECT tp.id, tp.name, tp.description, tp.photo_url as photoUrl, 
               tp.latitude, tp.longitude, tp.address, c.name as category 
        FROM tourist_points tp 
        JOIN categories c ON tp.category_id = c.id
    """)
    List<TouristPointResponse> findAll();

    @Select("""
        SELECT tp.id, tp.name, tp.description, tp.photo_url as photoUrl, 
               tp.latitude, tp.longitude, tp.address, c.name as category 
        FROM tourist_points tp 
        JOIN categories c ON tp.category_id = c.id 
        WHERE tp.id = #{id}
    """)
    TouristPointResponse findById(Integer id);
}
