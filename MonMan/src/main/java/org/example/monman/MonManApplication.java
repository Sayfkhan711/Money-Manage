package org.example.monman;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MonManApplication {

    public static void main(String[] args) {
        SpringApplication.run(MonManApplication.class, args);
        System.out.println("MonManApplication started successfully!");
    }

}
