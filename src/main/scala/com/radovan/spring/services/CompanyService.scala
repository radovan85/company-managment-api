package com.radovan.spring.services

import com.radovan.spring.dto.CompanyDto

trait CompanyService {

  def addCompany(companyDto: CompanyDto):CompanyDto

  def getCompanyById(companyId:Long):CompanyDto

  def updateCompany(companyDto: CompanyDto,companyId:Long):CompanyDto

  def deleteCompany(companyId:Long):Unit

  def listAll:Array[CompanyDto]


}
