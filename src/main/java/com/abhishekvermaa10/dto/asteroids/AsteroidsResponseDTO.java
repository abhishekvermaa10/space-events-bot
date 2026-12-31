package com.abhishekvermaa10.dto.asteroids;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class AsteroidsResponseDTO {

    @JsonProperty("near_earth_objects")
    private Map<LocalDate, List<AsteroidsNearEarthObjectsDTO>> nearEarthObjects;

}
