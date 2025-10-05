package com.radovan.spring.entity

import jakarta.persistence.{Column, Entity, FetchType, GeneratedValue, GenerationType, Id, JoinColumn, ManyToOne, Table}

import scala.beans.BeanProperty

@Entity
@Table(name="employees")
@SerialVersionUID(1L)
class EmployeeEntity extends Serializable{

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  @BeanProperty var id:java.lang.Long = _

  @Column(nullable=false,length = 75)
  @BeanProperty var name:String = _

  @Column(nullable=false,length = 75)
  @BeanProperty var position:String = _

  @Column(nullable=false)
  @BeanProperty var salary:Double = _

  @ManyToOne(fetch = FetchType.EAGER)
  @JoinColumn(nullable = false,name="company_id")
  @BeanProperty var company:CompanyEntity = _

  //beanProperty provides getters and setters
}
