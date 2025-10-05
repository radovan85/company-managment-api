package com.radovan.spring.controllers

import com.radovan.spring.exceptions.{DataNotValidatedException, ExistingInstanceException, InstanceUndefinedException}
import org.springframework.http.{HttpStatus, ResponseEntity}
import org.springframework.web.bind.annotation.{ExceptionHandler, RestControllerAdvice}

@RestControllerAdvice
class ErrorsController {

  @ExceptionHandler(Array(classOf[DataNotValidatedException]))
  def handleDataNotValidatedException(error: Error):ResponseEntity[String] = {
    new ResponseEntity(error.getMessage, HttpStatus.BAD_REQUEST)
  }

  @ExceptionHandler(Array(classOf[ExistingInstanceException]))
  def handleExistingInstanceException(error: Error):ResponseEntity[String] = {
    new ResponseEntity(error.getMessage, HttpStatus.CONFLICT)
  }

  @ExceptionHandler(Array(classOf[InstanceUndefinedException]))
  def handleInstanceUndefinedException(error: Error):ResponseEntity[String] = {
    new ResponseEntity(error.getMessage, HttpStatus.UNPROCESSABLE_ENTITY)
  }
}
