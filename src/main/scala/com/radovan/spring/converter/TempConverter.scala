package com.radovan.spring.converter

import com.radovan.spring.dto.{CompanyDto, EmployeeDto}
import com.radovan.spring.entity.{CompanyEntity, EmployeeEntity}
import com.radovan.spring.repositories.{CompanyRepository, EmployeeRepository}
import org.modelmapper.ModelMapper
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

import scala.collection.mutable.ArrayBuffer
import scala.jdk.CollectionConverters._

//converts entity to dto and vice-versa
@Component
class TempConverter {

  private var mapper: ModelMapper = _ //requires bean
  private var companyRepository: CompanyRepository = _
  private var employeeRepository: EmployeeRepository = _

  @Autowired
  private def initialize(mapper: ModelMapper, companyRepository: CompanyRepository,
                         employeeRepository: EmployeeRepository): Unit = {
    this.mapper = mapper
    this.companyRepository = companyRepository
    this.employeeRepository = employeeRepository
  }

  def companyEntityToDto(companyEntity: CompanyEntity): CompanyDto = {
    val returnValue = mapper.map(companyEntity, classOf[CompanyDto])
    val employeesOption = Option(companyEntity.getEmployees())
    val employeesIds = new ArrayBuffer[java.lang.Long]()
    employeesOption match {
      case Some(employees) =>
        employees.asScala.foreach(employeeEntity => employeesIds += employeeEntity.getId())
      case None =>
    }

    returnValue.setEmployeesIds(employeesIds.toArray)
    returnValue
  }


  def companyDtoToEntity(companyDto: CompanyDto): CompanyEntity = {
    val returnValue = mapper.map(companyDto, classOf[CompanyEntity])
    val employeesIdsOption = Option(companyDto.getEmployeesIds())
    val employees = new ArrayBuffer[EmployeeEntity]()
    employeesIdsOption match {
      case Some(employeesIds) =>
        employeesIds.foreach(employeeId => {
          employeeRepository.findById(employeeId).ifPresent(employeeEntity => employees += employeeEntity)
        })
      case None =>
    }

    returnValue.setEmployees(employees.asJava)
    returnValue
  }


  def employeeEntityToDto(employeeEntity: EmployeeEntity): EmployeeDto = {
    val returnValue = mapper.map(employeeEntity, classOf[EmployeeDto])
    val companyOption = Option(employeeEntity.getCompany())
    companyOption match {
      case Some(companyEntity) => returnValue.setCompanyId(companyEntity.getId())
      case None =>
    }
    returnValue
  }


  def employeeDtoToEntity(employeeDto: EmployeeDto): EmployeeEntity = {
    val returnValue = mapper.map(employeeDto, classOf[EmployeeEntity])
    val companyIdOption = Option(employeeDto.getCompanyId())
    companyIdOption match {
      case Some(companyId) =>
        companyRepository.findById(companyId).ifPresent(companyEntity => returnValue.setCompany(companyEntity))
      case None =>
    }
    returnValue
  }
}
