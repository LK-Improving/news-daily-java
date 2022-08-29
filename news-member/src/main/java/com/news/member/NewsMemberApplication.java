package com.news.member;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class NewsMemberApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewsMemberApplication.class, args);
    }

}
