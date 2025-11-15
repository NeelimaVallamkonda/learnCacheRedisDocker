package com.lld.learncacheredisdocker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class LearnCacheRedisDockerApplication {

    public static void main(String[] args) {
        SpringApplication.run(LearnCacheRedisDockerApplication.class, args);
    }

}
