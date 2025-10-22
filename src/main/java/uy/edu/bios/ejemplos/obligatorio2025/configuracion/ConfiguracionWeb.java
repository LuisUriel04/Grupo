package uy.edu.bios.ejemplos.obligatorio2025.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class ConfiguracionWeb implements WebMvcConfigurer {

    @Value("${bwk.ruta-imagenes-postulantes}")
    private String rutaImagenesPostulantes;


    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/imagenes-postulantes/**").addResourceLocations("file:" + rutaImagenesPostulantes + "/");
    }
    

}





