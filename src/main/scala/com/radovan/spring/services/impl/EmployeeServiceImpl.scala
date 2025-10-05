package com.radovan.spring.services.impl

import com.radovan.spring.converter.TempConverter
import com.radovan.spring.dto.EmployeeDto
import com.radovan.spring.exceptions.InstanceUndefinedException
import com.radovan.spring.repositories.EmployeeRepository
import com.radovan.spring.services.{CompanyService, EmployeeService}
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

import scala.jdk.CollectionConverters._

@Service
class EmployeeServiceImpl extends EmployeeService {

  private var employeeRepository: EmployeeRepository = _
  private var tempConverter: TempConverter = _
  private var companyService: CompanyService = _

  @Autowired
  private def initialize(employeeRepository: EmployeeRepository, tempConverter: TempConverter,
                         companyService: CompanyService): Unit = {
    this.employeeRepository = employeeRepository
    this.tempConverter = tempConverter
    this.companyService = companyService
  }

  @Transactional
  override def addEmployee(employeeDto: EmployeeDto): EmployeeDto = {
    companyService.getCompanyById(employeeDto.getCompanyId())
    val storedEmployee = employeeRepository.save(tempConverter.employeeDtoToEntity(employeeDto))
    tempConverter.employeeEntityToDto(storedEmployee)
  }

  @Transactional(readOnly = true)
  override def getEmployeeById(employeeId: Long): EmployeeDto = {
    val employeeOption = Option(employeeRepository.findById(employeeId).orElse(null))
    employeeOption match {
      case Some(employeeEntity) => tempConverter.employeeEntityToDto(employeeEntity)
      case None => throw new InstanceUndefinedException(new Error("The employee has not been found"))
    }
  }

  @Transactional
  override def updateEmployee(employeeDto: EmployeeDto, employeeId: Long): EmployeeDto = {
    val currentEmployee = getEmployeeById(employeeId)
    companyService.getCompanyById(employeeDto.getCompanyId())
    employeeDto.setId(currentEmployee.getId())
    val updatedEmployee = employeeRepository.saveAndFlush(tempConverter.employeeDtoToEntity(employeeDto))
    tempConverter.employeeEntityToDto(updatedEmployee)
  }

  @Transactional
  override def deleteEmployee(employeeId: Long): Unit = {
    getEmployeeById(employeeId)
    employeeRepository.deleteById(employeeId)
    employeeRepository.flush()
  }

  @Transactional(readOnly = true)
  override def listAll: Array[EmployeeDto] = {
    employeeRepository.findAll().asScala.collect {
      case employeeEntity => tempConverter.employeeEntityToDto(employeeEntity)
    }.toArray
  }

  @Transactional(readOnly = true)
  override def listAllByCompanyId(companyId: Long): Array[EmployeeDto] = {
    companyService.getCompanyById(companyId)
    employeeRepository.findAllByCompany(companyId).asScala.collect {
      case employeeEntity => tempConverter.employeeEntityToDto(employeeEntity)
    }.toArray
  }
}
