package com.radovan.spring.dto

import jakarta.validation.constraints.{NotEmpty, Size}

import scala.beans.BeanProperty

@SerialVersionUID(1L)
class CompanyDto extends Serializable {

  @BeanProperty var id:java.lang.Long = _ // possible null value

  @NotEmpty
  @Size(min=3,max=75)
  @BeanProperty var name:String = _

  @NotEmpty
  @Size(min=3,max=75)
  @BeanProperty var industry:String = _

  @BeanProperty var employeesIds:Array[java.lang.Long] = _
}
