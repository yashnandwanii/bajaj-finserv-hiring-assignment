package com.bajajfinserv;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    @Bean
    public CommandLineRunner run(ApiService apiService) {
        return args -> {
            System.out.println("=".repeat(80));
            System.out.println("Starting Bajaj Finserv Hiring Assignment Execution");
            System.out.println("=".repeat(80));
            
            apiService.executeAssignment();
            
            System.out.println("=".repeat(80));
            System.out.println("Assignment Execution Completed Successfully!");
            System.out.println("=".repeat(80));
        };
    }
}
