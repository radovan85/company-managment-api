package com.radovan.spring.entity

import java.util
import jakarta.persistence.{Column, Entity, FetchType, GeneratedValue, GenerationType, Id, OneToMany, Table}

import scala.beans.BeanProperty

@Entity
@Table(name="companies")
@SerialVersionUID(1L)
class CompanyEntity extends Serializable{

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @BeanProperty var id:java.lang.Long = _ // possible null value

  @Column(nullable = false,length = 75,unique = true)
  @BeanProperty var name:String = _

  @Column(nullable = false,length = 75)
  @BeanProperty var industry:String = _

  @OneToMany(fetch = FetchType.EAGER,orphanRemoval = true,mappedBy = "company")
  @BeanProperty var employees:util.List[EmployeeEntity] = _
}
