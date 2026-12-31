package com.claim.bootstrap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Map;

@SpringBootApplication(scanBasePackages = "com.claim")
@EnableScheduling
@EnableFeignClients(basePackages = "com.claim")
public class ClaimBootstrapApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(ClaimBootstrapApplication.class);
        application.setDefaultProperties(Map.of("spring.profiles.default", "local"));
        application.run(args);
    }
}
