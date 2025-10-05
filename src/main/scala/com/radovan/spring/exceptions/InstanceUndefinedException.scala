package com.radovan.spring.exceptions

import javax.management.RuntimeErrorException

class InstanceUndefinedException(val error: Error) extends RuntimeErrorException(error) {

}
