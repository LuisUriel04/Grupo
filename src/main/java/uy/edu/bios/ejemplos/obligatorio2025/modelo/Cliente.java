package uy.edu.bios.ejemplos.obligatorio2025.modelo;



import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;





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

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Oferta> ofertas = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "consultor_id") // Columna FK que une con Consultor
    private Consultor consultor;

    // Constructor por defecto
    public Cliente() { 
        super();
    }

    // Constructor con parámetros
    public Cliente(String usuario, String password, Long rut, String nombre, String url) {
        super(usuario, password);
        this.rut = rut;
        this.nombre = nombre;
        this.url = url;
    }

    // Getters y setters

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

    public List<Oferta> getOfertas() {
        return ofertas;
    }

    public void setOfertas(List<Oferta> ofertas) {
        this.ofertas = ofertas;
    }

    public Consultor getConsultor() {
        return consultor;
    }

    public void setConsultor(Consultor consultor) {
        this.consultor = consultor;
    }
}
