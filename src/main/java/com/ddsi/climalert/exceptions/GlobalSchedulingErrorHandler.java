package com.ddsi.climalert.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.util.ErrorHandler;

@Slf4j
public class GlobalSchedulingErrorHandler implements ErrorHandler
{
  @Override
  public void handleError(@NonNull Throwable t)
  {
    log.error("Excepcion global interceptada en tarea programada: {}", t.getMessage(), t);
  }
}
