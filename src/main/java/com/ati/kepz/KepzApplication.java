package com.ati.kepz;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
public class KepzApplication {

	public static void main(String[] args) {
		SpringApplication.run(KepzApplication.class, args);
	}

}
