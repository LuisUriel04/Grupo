package uy.edu.bios.ejemplos.obligatorio2025.modelo;


import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;




@Entity
@Table(name = "clientes")
public class Cliente extends Usuario {

    @NotNull
    @Digits(integer = 8, fraction = 0, message = "El RUT debe tener exactamente 8 dígitos")
    @Column(nullable = false, unique = true)
    @Id
    private Long rut;

    @NotNull
    @Column(nullable = false)
    private String nombre;

    // La URL puede estar vacía o ser nula
    private String url;

    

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