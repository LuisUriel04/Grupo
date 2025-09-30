package uy.edu.bios.ejemplos.obligatorio2025.modelo;


import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;




@Entity
@DiscriminatorValue("CLIENTE")

public class Cliente extends Usuario {

    @NotNull
    @Digits(integer = 8, fraction = 0, message = "El RUT debe tener exactamente 8 dígitos")
    @Column(unique = true) 
    
    private Long rut;

    
   @Column
    private String nombre;

    // La URL puede estar vacía o ser nula
    private String url;

    public Cliente() { 
        super();
    }

    public Cliente(String usuario, String password, Long rut, String nombre, String url) {
        super(usuario, password);
        this.rut = rut;
        this.nombre = nombre;
        this.url = url;
    }

    
    public Long getRut() {
        return rut;
    }

    public void setRut(Long rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}