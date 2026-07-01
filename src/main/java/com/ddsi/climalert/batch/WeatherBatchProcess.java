package com.ddsi.climalert.batch;

import com.ddsi.climalert.domain.WeatherRecord;
import com.ddsi.climalert.services.EmailNotificationService;
import com.ddsi.climalert.services.WeatherRecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class WeatherBatchProcess
{
  private final WeatherRecordService weatherRecordService;
  private final EmailNotificationService emailNotificationService;

  private static final String DEFAULT_LOCATION = "CABA";

  @Scheduled(fixedRate = 300000)
  public void fetchWeatherDataJob()
  {
    log.info("Running fetchWeatherDataJob...");
    weatherRecordService.fetchAndSaveWeatherData(DEFAULT_LOCATION);
  }

  @Scheduled(fixedRate = 60000)
  public void analyzeWeatherAlertsJob()
  {
    log.info("Running analyzeWeatherAlertsJob...");
    WeatherRecord record = weatherRecordService.getLatestRecord();

    if (record == null)
    {
      log.info("No weather records found to analyze.");
      return;
    }

    if (record.getTemperature() <= 35 || record.getHumidity() <= 60)
    {
      log.info("Conditions are normal. No alert needed.");
      return;
    }

    log.warn("CRITICAL CONDITIONS MET! Triggering alert.");
    emailNotificationService.sendAlert(record);
  }
}
