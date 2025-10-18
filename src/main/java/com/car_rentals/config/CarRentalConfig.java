package com.car_rentals.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CarRentalConfig {

	@Bean
	public ModelMapper beanOfModelMapper() {
		return new ModelMapper();
		
	}
}
