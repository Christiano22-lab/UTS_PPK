package com.polstat.himadastis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HimadaStisApplication {

    public static void main(String[] args) {
        SpringApplication.run(HimadaStisApplication.class, args);
        System.out.println("==============================================");
        System.out.println("HIMADA STIS Web Service is running!");
        System.out.println("API Documentation: http://localhost:8080/swagger-ui.html");
        System.out.println("==============================================");
    }
}