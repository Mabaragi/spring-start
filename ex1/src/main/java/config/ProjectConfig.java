package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import main.Parrot;

@Configuration
public class ProjectConfig{

    @Bean
    Parrot parrot(){
        Parrot p = new Parrot();
        p.setName("Koko");
        return p;    
    }
}