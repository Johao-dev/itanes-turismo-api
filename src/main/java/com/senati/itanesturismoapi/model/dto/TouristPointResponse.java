package com.senati.itanesturismoapi.model.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TouristPointResponse {
    private Integer id;
    private String name;
    private String category;
    private String description;
    private String photoUrl;
    private Double latitude;
    private Double longitude;
    private String address;
}