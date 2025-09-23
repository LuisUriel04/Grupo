package uy.edu.bios.ejemplos.obligatorio2025.configuracion;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

//Configura la aplicacion para poder usar imagnes estaticas 
//las imágenes de los productos están en una ruta específica del sistema de archivos y se pueden acceder a través de una URL específica.
// http://localhost:8080/imagenes-clientes
// configuramos el archivo valores.properties  La ruta real donde se encuentran las imágenes es determinada por el valor de la propiedad bwk.ruta-imagenes-clientes en dicho arch


    
@Configuration


public class ConfiguracionWeb implements WebMvcConfigurer {

    @Value("${bwk.ruta-imagenes-clientes}") 
    private String rutaImagenesClientes;   

  

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/imagenes-clientes/**").addResourceLocations("file:" + rutaImagenesClientes + "/");
    }

}



