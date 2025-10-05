package com.radovan.spring.repositories

import java.util
import com.radovan.spring.entity.EmployeeEntity
import org.springframework.data.jpa.repository.{JpaRepository, Query}
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
trait EmployeeRepository extends JpaRepository[EmployeeEntity, java.lang.Long]{

  @Query(value="select * from employees where company_id = :companyId",nativeQuery = true)
  def findAllByCompany(@Param("companyId") companyId:Long):util.List[EmployeeEntity]
}
