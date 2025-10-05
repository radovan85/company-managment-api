package com.radovan.spring.dto

import jakarta.validation.constraints.{DecimalMax, DecimalMin, NotEmpty, NotNull, Positive, Size}

import scala.beans.BeanProperty

@SerialVersionUID(1L)
class EmployeeDto extends Serializable {

  @BeanProperty var id:java.lang.Long = _

  @NotEmpty
  @Size(min=5,max=75)
  @BeanProperty var name:String = _

  @NotEmpty
  @Size(min=3,max=75)
  @BeanProperty var position:String = _

  @NotNull
  @DecimalMin(value="1000.00")
  @DecimalMax(value="15000.00")
  @BeanProperty var salary:Double = _

  @NotNull
  @Positive
  @BeanProperty var companyId:java.lang.Long = _
}
