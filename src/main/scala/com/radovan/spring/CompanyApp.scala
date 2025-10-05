package com.radovan.spring

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication

@SpringBootApplication
class CompanyApp

object CompanyApp {
  def main(args: Array[String]): Unit = {
    SpringApplication.run(classOf[CompanyApp], args: _*)
  }
}

