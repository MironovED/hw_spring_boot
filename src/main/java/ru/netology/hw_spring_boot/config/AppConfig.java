package ru.netology.hw_spring_boot.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.hw_spring_boot.profiles.DevProfile;
import ru.netology.hw_spring_boot.profiles.ProductionProfile;
import ru.netology.hw_spring_boot.profiles.SystemProfile;

@Configuration
public class AppConfig {

    @Bean
    @ConditionalOnProperty("netology.profile.dev")
    public SystemProfile devProfile() {
        return new DevProfile();
    }

    @Bean
    @ConditionalOnProperty("netology.profile.prod")
    public SystemProfile prodProfile() {
        return new ProductionProfile();
    }
}
