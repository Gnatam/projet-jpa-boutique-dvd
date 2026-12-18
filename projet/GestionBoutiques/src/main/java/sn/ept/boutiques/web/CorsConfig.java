package sn.ept.boutiques.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Autorise le front Angular (ng serve sur le port 4200) à appeler l'API REST. */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${app.cors.origines}")
    private String[] origines;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**").allowedOrigins(origines).allowedMethods("GET", "POST", "PUT", "DELETE");
    }
}
