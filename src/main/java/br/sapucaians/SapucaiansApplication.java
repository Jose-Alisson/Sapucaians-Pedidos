package br.sapucaians;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SapucaiansApplication {

	public static void main(String[] args) {
		SpringApplication.run(SapucaiansApplication.class, args);
	}

}
