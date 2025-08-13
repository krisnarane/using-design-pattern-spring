package br.com.julia.using_design_pattern_spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class UsingDesignPatternSpringApplication {

	public static void main(String[] args) {
		SpringApplication.run(UsingDesignPatternSpringApplication.class, args);
	}

}
