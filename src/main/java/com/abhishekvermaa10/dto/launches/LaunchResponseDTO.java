package com.abhishekvermaa10.dto.launches;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.ArrayList;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class LaunchResponseDTO {

    private ArrayList<LaunchResultDTO> result;

}
