package com.dishawo.backend_api;


import com.dishawo.backend_api.model.PlayerScore;
import com.dishawo.backend_api.repository.ScoreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BackendApiApplication {    

    public static void main(String[] args) {
        SpringApplication.run(BackendApiApplication.class, args);
    }

    @Bean
    CommandLineRunner initSystem(ScoreRepository repository) {
        return args -> {
            // 1. Isi Data Dummy ke Database
            PlayerScore p1 = new PlayerScore();
            p1.setUsername("Elano_Ali"); p1.setScore(9500);
            repository.save(p1);

            PlayerScore p2 = new PlayerScore();
            p2.setUsername("Ersha_Inspiration"); p2.setScore(8800);
            repository.save(p2);

            // 2. Jalankan Kontrol Logika di Terminal
           
           
        };
    }
}