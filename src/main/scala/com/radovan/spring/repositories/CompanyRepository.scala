package com.radovan.spring.repositories

import com.radovan.spring.entity.CompanyEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
trait CompanyRepository extends JpaRepository[CompanyEntity, java.lang.Long]{

  def findByName(name:String):Option[CompanyEntity]
}
