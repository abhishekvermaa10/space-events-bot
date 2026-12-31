package com.abhishekvermaa10.dto.asteroids;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class AsteroidsMissDistanceDTO {

    private String kilometers;

}
