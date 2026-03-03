package com.groupeisi.m2gl.mspaiements;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@EnableCaching
public class MsPaiementsApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsPaiementsApplication.class, args);
    }

}
