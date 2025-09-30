package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

@Entity
@DiscriminatorValue("POSTULANTE")
public class Postulante extends Usuario {
    
  
   @NotNull(message = "El CI no puede ser nulo")
 @Size(min = 7, max = 8, message = "El CI debe tener entre 7 y 8 dígitos.")
  @Column(unique = true)
   
   private String ci;
   
    @NotNull(message = "El nombre completo no puede ser nulo")
    private String nombreComp;
   
     @NotNull(message = "La fecha de nacimiento no puede ser nula")
    @Past(message = "La fecha de nacimiento debe ser anterior a la fecha actual")
    private LocalDate fechaNac;
    
    //@NotNull(message = "El departamento no puede estar vacio")
    @Column(length = 50)
    private String departamento;
   
   @ManyToMany
    @JoinTable(
        name = "postulante_oferta", // nombre de la tabla intermedia
        joinColumns = @JoinColumn(name = "postulante_id"), // FK a postulante
        inverseJoinColumns = @JoinColumn(name = "oferta_id") // FK a oferta
    )
    private List<Oferta> ofertas = new ArrayList<>();



   
    public String getCi() {
        
        return ci;
    }
    public void setCi(String ci) {
        
        this.ci = ci;
    }
    public String getNombreComp() {
        
        return nombreComp;
    }
    public void setNombreComp(String nombreComp) {
        
        this.nombreComp = nombreComp;
    }
    public LocalDate getFechaNac() {
        
        return fechaNac;
    }
    public void setFechaNac(LocalDate fechaNac) {
        
        this.fechaNac = fechaNac;
    }
    public String getDepartamento() {
       
        return departamento;
    }
    public void setDepartamento(String departamento) {
        
        this.departamento = departamento;
  
  
    }
    
     public Postulante() {
        super();
}
    
    
    
    public Postulante(String usuario, String password, String ci, String nombreComp, LocalDate fechaNac,
            String departamento) {
        
        
                super(usuario, password);
        this.ci = ci;
        this.nombreComp = nombreComp;
        this.fechaNac = fechaNac;
        this.departamento = departamento;
    }




}

    
   
   
   