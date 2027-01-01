package com.example.creatorstorev2;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CreatorStoreV2Application {

    public static void main(String[] args) {

        // Configuration of Dotenv java
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

        dotenv.entries().forEach((entry) -> System.getProperty(
                entry.getKey(), entry.getValue()
        ));
        SpringApplication.run(CreatorStoreV2Application.class, args);
    }

}
