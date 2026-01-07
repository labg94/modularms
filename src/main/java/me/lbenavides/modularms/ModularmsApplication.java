package me.lbenavides.modularms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication(scanBasePackages = "me.lbenavides.modularms.config")
public class ModularmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(ModularmsApplication.class, args);
    }

}
