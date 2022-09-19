package com.news.member;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients(basePackages = "com.news.member.feign")
@SpringBootApplication
@EnableDiscoveryClient
public class NewsMemberApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewsMemberApplication.class, args);
    }

}
