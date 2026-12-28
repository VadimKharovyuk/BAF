package com.example.fakebaf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

// Точка запуска фейкового BAF
@SpringBootApplication
@EnableScheduling // включает обмен по расписанию
public class FakeBafApplication {

    public static void main(String[] args) {
        SpringApplication.run(FakeBafApplication.class, args);
    }

}
