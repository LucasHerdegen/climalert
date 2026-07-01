package com.ddsi.climalert.services;

import com.ddsi.climalert.clients.WeatherClient;
import com.ddsi.climalert.domain.WeatherRecord;
import com.ddsi.climalert.dtos.WeatherResponseDTO;
import com.ddsi.climalert.repositories.WeatherRecordRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class WeatherRecordService
{
  private final WeatherClient weatherClient;
  private final WeatherRecordRepository weatherRecordRepository;

  public void fetchAndSaveWeatherData(String location)
  {
    log.info("Fetching weather data for location: {}", location);

    WeatherResponseDTO response = weatherClient.getCurrentWeather(location);

    if (response != null && response.getCurrent() != null)
    {
      WeatherRecord record = WeatherRecord.builder()
          .location(location)
          .temperature(response.getCurrent().getTempC())
          .humidity(response.getCurrent().getHumidity())
          .timestamp(LocalDateTime.now())
          .build();

      weatherRecordRepository.save(record);
    }
  }

  public WeatherRecord getLatestRecord()
  {
    return weatherRecordRepository.findTopByOrderByTimestampDesc().orElse(null);
  }
}
