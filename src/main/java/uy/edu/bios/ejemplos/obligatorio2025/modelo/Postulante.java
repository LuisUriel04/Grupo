package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;

import jakarta.persistence.Entity;

import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "postulantes")
public class Postulante extends Usuario {
    
  
@NotBlank
@Size(min = 7, max = 8)
@Pattern(regexp = "\\d+", message = "La cédula solo puede contener números")
@Column(nullable = false, length = 8)
   
   private String ci;
   
      @NotBlank
      @Size(max = 50)
      @Column(nullable = false, length = 50)
   
    private String nombreComp;
   
     
   @NotNull
   @PastOrPresent
    private LocalDate fechaNac;
    
      @NotBlank
      @Size(max = 50)
      @Column(nullable = false, length = 50)
    
    private String departamento;
   
    private boolean tieneArchivo;

   
@OneToMany(mappedBy = "postulante", cascade = CascadeType.ALL)
private List<Postulacion> postulaciones = new ArrayList<>();


   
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
    
public boolean getTieneArchivo() {
        return tieneArchivo;
    }

    public void setTieneArchivo(boolean tieneArchivo) {
        this.tieneArchivo = tieneArchivo;
    }
    




     public Postulante() {
        super();
}
    
    
    
    public Postulante(String usuario, String password, String ci, String nombreComp, LocalDate fechaNac,
            String departamento,boolean tieneArchivo) {
        
        
                super(usuario, password, true);
        this.ci = ci;
        this.nombreComp = nombreComp;
        this.fechaNac = fechaNac;
        this.departamento = departamento;
        this.tieneArchivo = tieneArchivo;
    }




}

    
   
   
   