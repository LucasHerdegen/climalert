package com.ddsi.climalert.batch;

import com.ddsi.climalert.domain.WeatherRecord;
import com.ddsi.climalert.services.EmailNotificationService;
import com.ddsi.climalert.services.WeatherRecordService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;



import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class WeatherBatchProcessTest
{
    @Mock
    private WeatherRecordService weatherRecordService;

    @Mock
    private EmailNotificationService emailNotificationService;

    @InjectMocks
    private WeatherBatchProcess weatherBatchProcess;

    @Test
    void testAnalyzeWeatherAlertsJob_shouldSendAlert_whenConditionsAreCritical()
    {
        WeatherRecord record = new WeatherRecord();
        record.setTemperature(36.0);
        record.setHumidity(65);

        when(weatherRecordService.getLatestRecord()).thenReturn(record);

        weatherBatchProcess.analyzeWeatherAlertsJob();

        verify(emailNotificationService, times(1)).sendAlert(record);
    }

    @Test
    void testAnalyzeWeatherAlertsJob_shouldNotSendAlert_whenTemperatureIsLow()
    {
        WeatherRecord record = new WeatherRecord();
        record.setTemperature(34.0);
        record.setHumidity(65);

        when(weatherRecordService.getLatestRecord()).thenReturn(record);

        weatherBatchProcess.analyzeWeatherAlertsJob();

        verify(emailNotificationService, never()).sendAlert(any());
    }

    @Test
    void testAnalyzeWeatherAlertsJob_shouldNotSendAlert_whenHumidityIsLow()
    {
        WeatherRecord record = new WeatherRecord();
        record.setTemperature(36.0);
        record.setHumidity(50);

        when(weatherRecordService.getLatestRecord()).thenReturn(record);

        weatherBatchProcess.analyzeWeatherAlertsJob();

        verify(emailNotificationService, never()).sendAlert(any());
    }
    
    @Test
    void testAnalyzeWeatherAlertsJob_shouldNotSendAlert_whenNoRecord()
    {
        when(weatherRecordService.getLatestRecord()).thenReturn(null);

        weatherBatchProcess.analyzeWeatherAlertsJob();

        verify(emailNotificationService, never()).sendAlert(any());
    }
}
