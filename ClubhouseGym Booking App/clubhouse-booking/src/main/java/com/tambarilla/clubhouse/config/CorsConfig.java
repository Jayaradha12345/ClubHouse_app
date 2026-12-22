package com.tambarilla.clubhouse.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS Configuration to allow frontend (HTML, CSS, JS) 
 * to make API calls to this Spring Boot backend.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}
// addMapping("/api/**"): Tells Spring Boot to attach CORS permission headers to all endpoints starting with /api/.
// allowedOrigins("*"): Tells the browser: "Any frontend client is allowed to talk to this backend."
// allowedMethods(...): Allows GET, POST, PUT, DELETE, and OPTIONS (pre-flight checks).
// allowedHeaders("*"): Allows the frontend to send custom request headers (like Content-Type: application/json).
