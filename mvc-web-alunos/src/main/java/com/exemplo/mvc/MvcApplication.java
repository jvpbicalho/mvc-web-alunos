package com.exemplo.mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação Spring Boot.
 * Ao executar o método main, sobe um servidor web embarcado (Tomcat)
 * na porta 8080 e carrega automaticamente Controllers e Views.
 */
@SpringBootApplication
public class MvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(MvcApplication.class, args);
    }
}
