package org.example.tdecomm;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TdEcommApplication {

    public static void main(String[] args) {
        // Load .env variables from the project root directory
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing() // Prevents crashes when deploying to platforms like Vercel/Render where system env variables are set directly
                .load();

        // Inject variables into Spring system properties dynamically
        dotenv.entries().forEach(entry ->
                System.setProperty(entry.getKey(), entry.getValue())
        );

        SpringApplication.run(TdEcommApplication.class, args);
    }
}