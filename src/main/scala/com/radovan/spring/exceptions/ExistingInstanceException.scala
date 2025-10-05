package com.radovan.spring.exceptions

import javax.management.RuntimeErrorException

class ExistingInstanceException(val error: Error) extends RuntimeErrorException(error){

}
