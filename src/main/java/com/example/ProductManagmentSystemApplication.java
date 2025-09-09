package com.example;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductManagmentSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductManagmentSystemApplication.class, args);
	}
	
	@Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        // Optional: integrate with Spring’s BeanFactory
        // mapper.getConfiguration().setProvider(SpringIntegration.fromSpring(beanFactory));
        return mapper;
    }

}
