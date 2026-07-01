package com.ddsi.climalert.services;

import com.ddsi.climalert.domain.WeatherRecord;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailNotificationService
{
  private final JavaMailSender emailSender;

  @Value("${climalert.mail.to}")
  private String mailTo;

  public void sendAlert(WeatherRecord record)
  {
    log.info("Sending alert email for extreme conditions: Temp {}, Humidity {}",
        record.getTemperature(), record.getHumidity());

    SimpleMailMessage message = new SimpleMailMessage();
    message.setFrom("noreply@clima.com");
    message.setTo(mailTo.split(","));
    message.setSubject("ALERTA METEOROLOGICA: Condiciones Extremas Detectadas");

    String text = String.format(
        "Se han detectado condiciones climaticas extremas en %s.\n\n" +
            "Detalle del registro:\n" +
            "- Temperatura: %.2f C\n" +
            "- Humedad: %d %%\n" +
            "- Fecha y Hora: %s\n\n" +
            "Por favor, tome las precauciones necesarias.",
        record.getLocation(),
        record.getTemperature(),
        record.getHumidity(),
        record.getTimestamp().toString()
    );

    message.setText(text);
    emailSender.send(message);

    log.info("Alert email sent successfully.");
  }
}
