package com.radovan.spring.controllers

import com.radovan.spring.dto.EmployeeDto
import com.radovan.spring.exceptions.DataNotValidatedException
import com.radovan.spring.services.EmployeeService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.{HttpStatus, ResponseEntity}
import org.springframework.validation.Errors
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.{DeleteMapping, GetMapping, PathVariable, PostMapping, PutMapping, RequestBody, RequestMapping, RestController}

@RestController
@RequestMapping(value = Array("/api/employees"))
class EmployeeController {

  @Autowired
  private var employeeService: EmployeeService = _

  @GetMapping
  def getAllEmployees: ResponseEntity[Array[EmployeeDto]] = new ResponseEntity(employeeService.listAll, HttpStatus.OK)

  @GetMapping(value = Array("/byCompany/{companyId}"))
  def getAllByCompanyId(@PathVariable("companyId") companyId: Long): ResponseEntity[Array[EmployeeDto]] = {
    new ResponseEntity(employeeService.listAllByCompanyId(companyId), HttpStatus.OK)
  }

  @GetMapping(value = Array("/{id}"))
  def getEmployeeDetails(@PathVariable("id") employeeId: Long): ResponseEntity[EmployeeDto] = {
    new ResponseEntity(employeeService.getEmployeeById(employeeId), HttpStatus.OK)
  }

  @PostMapping
  def saveEmployee(@RequestBody @Validated employeeDto: EmployeeDto, errors: Errors): ResponseEntity[String] = {
    if (errors.hasErrors) throw new DataNotValidatedException(new Error("Employee data has not been validated!"))

    else {
      val storedEmployee = employeeService.addEmployee(employeeDto)
      new ResponseEntity(s"Employee with id ${storedEmployee.getId()} has been stored!", HttpStatus.CREATED)
    }
  }

  @PutMapping(value = Array("/{id}"))
  def updateEmployee(@RequestBody @Validated employeeDto: EmployeeDto, errors: Errors,
                     @PathVariable("id") employeeId: Long): ResponseEntity[String] = {

    if (errors.hasErrors) throw new DataNotValidatedException(new Error("Employee data has not been validated!"))

    else {
      val updatedEmployee = employeeService.updateEmployee(employeeDto, employeeId)
      new ResponseEntity(s"Employee with id ${updatedEmployee.getId()} has been updated!", HttpStatus.OK)
    }
  }

  @DeleteMapping(value = Array("/{id}"))
  def deleteEmployee(@PathVariable("id") employeeId: Long): ResponseEntity[String] = {
    employeeService.deleteEmployee(employeeId)
    new ResponseEntity(s"The employee with id $employeeId has been removed", HttpStatus.OK)
  }
}
