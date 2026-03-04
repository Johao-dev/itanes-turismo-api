package com.senati.itanesturismoapi.model;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Favorite {

    private Integer userId;
    private Integer touristPointId;
    private LocalDateTime createdAt;
}
