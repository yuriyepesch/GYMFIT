package com.gymfit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins(
                           "https://solid-palm-tree-jr7rv97qggr7hvg-5500.app.github.dev",
                            "https://ga10-aa3-ev01-despliegue.netlify.app",
                            "https://gymfit-gq8n.netlify.app"
                        )
                        .allowedMethods(
                            "GET",
                            "POST",
                            "PUT",
                            "DELETE",
                            "OPTIONS"
                        )
                        .allowedHeaders("*");
            }
        };
    }
}
