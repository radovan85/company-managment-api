package com.radovan.spring.controllers

import com.radovan.spring.dto.CompanyDto
import com.radovan.spring.exceptions.DataNotValidatedException
import com.radovan.spring.services.CompanyService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.{HttpStatus, ResponseEntity}
import org.springframework.validation.Errors
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.{DeleteMapping, GetMapping, PathVariable, PostMapping, PutMapping, RequestBody, RequestMapping, RestController}

@RestController
@RequestMapping(value = Array("/api/companies"))
class CompanyController {

  @Autowired
  private var companyService: CompanyService = _

  @GetMapping
  def getAllCompanies: ResponseEntity[Array[CompanyDto]] = new ResponseEntity(companyService.listAll, HttpStatus.OK)

  @GetMapping(value = Array("/{id}"))
  def getCompanyDetails(@PathVariable("id") companyId: Long): ResponseEntity[CompanyDto] = {
    new ResponseEntity(companyService.getCompanyById(companyId), HttpStatus.OK)
  }

  @PostMapping
  def saveCompany(@RequestBody @Validated companyDto: CompanyDto, errors: Errors): ResponseEntity[String] = {
    if (errors.hasErrors) throw new DataNotValidatedException(new Error("Company data has not been validated!"))

    else {
      val storedCompany = companyService.addCompany(companyDto)
      new ResponseEntity(s"The company with id ${storedCompany.getId()} has been stored!", HttpStatus.CREATED)
    }
  }

  @PutMapping(value = Array("/{id}"))
  def updateCompany(@RequestBody @Validated companyDto: CompanyDto, errors: Errors,
                    @PathVariable("id") companyId: Long): ResponseEntity[String] = {

    if (errors.hasErrors) throw new DataNotValidatedException(new Error("Company data has not been validated!"))

    else {
      val updatedCompany = companyService.updateCompany(companyDto, companyId)
      new ResponseEntity(s"The company with id ${updatedCompany.getId()} has been updated!", HttpStatus.OK)
    }
  }


  @DeleteMapping(value = Array("/{id}"))
  def deleteCompany(@PathVariable("id") companyId: Long): ResponseEntity[String] = {
    companyService.deleteCompany(companyId)
    new ResponseEntity(s"The company with id $companyId has been removed!", HttpStatus.OK)
  }


}
