package com.demo.parent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class ParentWebApplication extends SpringBootServletInitializer {
    public static void main(String[] args) {
        SpringApplication.run(ParentWebApplication.class, args);
    }
}
