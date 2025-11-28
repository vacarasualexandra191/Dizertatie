package com.finance.ed.educatie_financiara;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties
public class EducatieFinanciaraApplication {

	public static void main(String[] args) {
		SpringApplication.run(EducatieFinanciaraApplication.class, args);
	}

}
