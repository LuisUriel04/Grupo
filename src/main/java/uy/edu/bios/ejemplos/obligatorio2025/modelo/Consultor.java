package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("CONSULTOR")
public class Consultor extends Usuario {


    public Consultor() {
        super();
}
public Consultor(String usuario, String password) {
        super(usuario, password);

   
    }

    
    }
