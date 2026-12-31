package com.abhishekvermaa10.dto.asteroids;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class AsteroidsCloseApproachDatumDTO {

    @JsonProperty("close_approach_date")
    private String closeApproachDate;

    @JsonProperty("miss_distance")
    private AsteroidsMissDistanceDTO missDistance;

}
