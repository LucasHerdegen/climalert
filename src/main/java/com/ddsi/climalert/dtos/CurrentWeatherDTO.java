package com.ddsi.climalert.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CurrentWeatherDTO
{
  @JsonProperty("temp_c")
  private double tempC;

  private int humidity;
}
