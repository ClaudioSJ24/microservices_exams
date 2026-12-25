package com.sanchez.microservicios_exams.app.exams;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan({"com.sanchez.microservicio_commons.app.commons.models.entity"})
public class MicroserviciosExamsApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviciosExamsApplication.class, args);
	}

}
