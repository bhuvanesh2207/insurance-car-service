package com.insurance.carIncservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CarIncServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CarIncServiceApplication.class, args);
	}

}
