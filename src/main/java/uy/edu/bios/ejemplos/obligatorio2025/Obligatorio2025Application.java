package uy.edu.bios.ejemplos.obligatorio2025;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:valores.properties") //cargar archivos de propiedades externos a las ubicaciones predeterminadas busca el archivo que generamos valores.properties
public class Obligatorio2025Application {

	public static void main(String[] args) {
		SpringApplication.run(Obligatorio2025Application.class, args);
	}


	
}
