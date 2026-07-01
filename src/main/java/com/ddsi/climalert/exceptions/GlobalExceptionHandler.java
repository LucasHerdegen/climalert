package com.ddsi.climalert.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler
{
  @ExceptionHandler(Exception.class)
  public ResponseEntity<String> handleAllExceptions(Exception ex)
  {
    log.error("Excepcion global interceptada en controlador: {}", ex.getMessage(), ex);
    return new ResponseEntity<>("Ocurrio un error en el servidor", HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
