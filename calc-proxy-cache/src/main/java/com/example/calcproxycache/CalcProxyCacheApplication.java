package com.example.calcproxycache;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CalcProxyCacheApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalcProxyCacheApplication.class, args);
    }
}
