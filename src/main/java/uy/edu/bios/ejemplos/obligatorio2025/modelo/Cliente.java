package uy.edu.bios.ejemplos.obligatorio2025.modelo;



import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;

import java.util.List;


import org.hibernate.validator.constraints.URL;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;




@Entity
@Table(name = "clientes")
public class Cliente extends Usuario {

    @NotNull
    @Digits(integer = 8, fraction = 0, message = "El RUT debe tener exactamente 8 dígitos")
    @Column(unique = true) 
   
    private Long rut;
     
    @NotBlank
    @Size(max=30)
    @Column(nullable = false, length = 30)
    private String nombre;

    
    
   
      @Column(nullable = true, length = 50) 
    private String url;

    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Oferta> ofertas = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "consultor_id") // Columna FK que une con Consultor
    private Consultor consultor;

    

   

    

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

       
    public Cliente() { 
        super();
    }

public Cliente(String usuario, String password, boolean activo,
               Long rut, String nombre, String url, 
               List<Oferta> ofertas, Consultor consultor) {
    super(usuario, password, activo);
    
    this.rut = rut;
    this.nombre = nombre;
    this.url = url;
    this.ofertas = ofertas;
    this.consultor = consultor;
}


}

