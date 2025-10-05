package com.radovan.spring.services

import com.radovan.spring.dto.EmployeeDto

trait EmployeeService {

  def addEmployee(employeeDto: EmployeeDto):EmployeeDto

  def getEmployeeById(employeeId:Long):EmployeeDto

  def updateEmployee(employeeDto: EmployeeDto,employeeId:Long):EmployeeDto

  def deleteEmployee(employeeId:Long):Unit

  def listAll:Array[EmployeeDto]

  def listAllByCompanyId(companyId:Long):Array[EmployeeDto]

}
