package com.demo.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class StudentConfig {

    @Bean
    CommandLineRunner commandLineRunner(
            StudentRepository repository){
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            Student first = new Student(
                    "Abhinav",
                    "555-0101",
                    "abhinav@example.com",
                    "2001-09-01"
            );
            Student second = new Student(
                    "Anurag",
                    "555-0102",
                    "anurag@example.com",
                    "2001-09-02"
            );
            repository.saveAll(List.of(first, second));
        };
    }

}
