package com.ddsi.climalert.clients;

import com.ddsi.climalert.dtos.WeatherResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class WeatherClient
{
  private final RestTemplate restTemplate;
  private final String apiUrl;
  private final String apiKey;

  public WeatherClient(
      @Value("${weather.api.url}") String apiUrl,
      @Value("${weather.api.key}") String apiKey)
  {
    this.restTemplate = new RestTemplate();
    this.apiUrl = apiUrl;
    this.apiKey = apiKey;
  }

  public WeatherResponseDTO getCurrentWeather(String location)
  {
    String url = UriComponentsBuilder.fromUriString(apiUrl)
        .queryParam("key", apiKey)
        .queryParam("q", location)
        .toUriString();

    return restTemplate.getForObject(url, WeatherResponseDTO.class);
  }
}
