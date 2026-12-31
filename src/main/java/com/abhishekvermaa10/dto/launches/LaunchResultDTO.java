package com.abhishekvermaa10.dto.launches;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class LaunchResultDTO {

    @JsonProperty("launch_description")
    private String launchDescription;

}
