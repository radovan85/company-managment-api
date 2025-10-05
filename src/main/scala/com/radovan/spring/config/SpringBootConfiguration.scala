package com.radovan.spring.config

import org.modelmapper.ModelMapper
import org.modelmapper.config.Configuration.AccessLevel
import org.modelmapper.convention.MatchingStrategies
import org.springframework.context.annotation.{Bean, ComponentScan, Configuration}
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration
@ComponentScan(basePackages = Array("com.radovan.spring"))
class SpringBootConfiguration extends WebMvcConfigurer {

  @Bean
  def getMapper: ModelMapper = {
    val returnValue = new ModelMapper
    returnValue.getConfiguration
      .setAmbiguityIgnored(true)
      .setFieldAccessLevel(AccessLevel.PRIVATE)
      .setMatchingStrategy(MatchingStrategies.STRICT)
    returnValue
  }
}
