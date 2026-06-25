package com.qv.ballet_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class BalletApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BalletApiApplication.class, args);
	}
}


