package com.senati.itanesturismoapi.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TouristPoint {

    private Integer id;
    private String name;
    private String description;
    private String photoUrl;
    private Double latitude;
    private Double longitude;
    private String address;
    private Integer categoryId;
}
