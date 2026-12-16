package com.resuming.service_reistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceReistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceReistryApplication.class, args);
	}

}
