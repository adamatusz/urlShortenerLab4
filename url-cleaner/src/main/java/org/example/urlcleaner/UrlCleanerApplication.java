package org.example.urlcleaner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class UrlCleanerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UrlCleanerApplication.class, args);
    }

}
