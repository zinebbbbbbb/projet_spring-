package com.example.service_vente;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ServiceVenteApplication {


	public static void main(String[] args) {
		SpringApplication.run(ServiceVenteApplication.class, args);
	}

}
