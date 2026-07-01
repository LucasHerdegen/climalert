package com.ddsi.climalert.dtos;

import lombok.Data;

@Data
public class WeatherResponseDTO
{
  private LocationDTO location;
  private CurrentWeatherDTO current;
}
