package com.vinoth.vehicle_service_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.vinoth.vehicle_service_management",
        "controller",
        "service"
})
@EnableJpaRepositories(basePackages = "repository")
public class VehicleServiceManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(VehicleServiceManagementApplication.class, args);
    }
}