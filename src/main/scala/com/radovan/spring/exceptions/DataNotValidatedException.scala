package com.radovan.spring.exceptions

import javax.management.RuntimeErrorException

class DataNotValidatedException(val error: Error) extends RuntimeErrorException(error){

}
