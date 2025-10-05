package com.radovan.spring.services.impl

import com.radovan.spring.converter.TempConverter
import com.radovan.spring.dto.CompanyDto
import com.radovan.spring.exceptions.{ExistingInstanceException, InstanceUndefinedException}
import com.radovan.spring.repositories.CompanyRepository
import com.radovan.spring.services.CompanyService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

import scala.jdk.CollectionConverters._

@Service
class CompanyServiceImpl extends CompanyService {

  private var companyRepository: CompanyRepository = _
  private var tempConverter: TempConverter = _

  @Autowired
  private def initialize(companyRepository: CompanyRepository, tempConverter: TempConverter): Unit = {
    this.companyRepository = companyRepository
    this.tempConverter = tempConverter
  }

  @Transactional
  override def addCompany(companyDto: CompanyDto): CompanyDto = {
    companyRepository.findByName(companyDto.getName()) match {
      case Some(value) => throw new ExistingInstanceException(new Error("This company exists already!"))
      case None =>
        val storedCompany = companyRepository.save(tempConverter.companyDtoToEntity(companyDto))
        tempConverter.companyEntityToDto(storedCompany)
    }
  }

  @Transactional(readOnly = true)
  override def getCompanyById(companyId: Long): CompanyDto = {
    val companyOption = Option(companyRepository.findById(companyId).orElse(null))
    companyOption match {
      case Some(companyEntity) => tempConverter.companyEntityToDto(companyEntity)
      case None => throw new InstanceUndefinedException(new Error("The company has not been found!"))
    }
  }

  @Transactional
  override def updateCompany(companyDto: CompanyDto, companyId: Long): CompanyDto = {
    val currentCompany = getCompanyById(companyId)
    companyRepository.findByName(companyDto.getName()) match {
      case Some(foundCompany) =>
        if (foundCompany.getId() != currentCompany.getId()) throw new ExistingInstanceException(new Error("This company exists already!"))

        else {
          companyDto.setId(currentCompany.getId())
          companyDto.setEmployeesIds(currentCompany.getEmployeesIds())
          val updatedCompany = companyRepository.saveAndFlush(tempConverter.companyDtoToEntity(companyDto))
          tempConverter.companyEntityToDto(updatedCompany)
        }
      case None =>
        companyDto.setId(currentCompany.getId())
        companyDto.setEmployeesIds(currentCompany.getEmployeesIds())
        val updatedCompany = companyRepository.saveAndFlush(tempConverter.companyDtoToEntity(companyDto))
        tempConverter.companyEntityToDto(updatedCompany)
    }
  }

  @Transactional
  override def deleteCompany(companyId: Long): Unit = {
    getCompanyById(companyId)
    companyRepository.deleteById(companyId)
    companyRepository.flush()
  }

  @Transactional(readOnly = true)
  override def listAll: Array[CompanyDto] = {
    companyRepository.findAll().asScala.collect {
      case companyEntity => tempConverter.companyEntityToDto(companyEntity)
    }.toArray
  }

}
