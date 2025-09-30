package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "ofertas")
public class Oferta {

    @Id
     
    private Integer id;
   
    @NotNull
    private LocalDate fechaPub;
    
    @NotNull
    @FutureOrPresent(message = "La fecha de cierre debe ser hoy o en el futuro.")
    private LocalDate fechaCierre;
    
    @NotNull
    private String titulo;
   
    @ManyToOne 
    @NotNull
    
    @JoinColumn(name = "area_nombre", referencedColumnName = "nombre", nullable = false) 
    private Area area;
   
    @NotNull
    private String descripcion;
    

    private  Integer vacantes;
    
    
     @ManyToMany(mappedBy = "ofertas")
    private List<Postulante> postulantes = new ArrayList<>();
    
    @ManyToOne
@JoinColumn(name = "cliente_id", nullable = false)
private Cliente cliente;



    @Min(value = 1, message = "El número de vacantes debe ser al menos 1.")
    public Integer getId() {
       
        return id;
    }
    public void setId(Integer id) {
        
        this.id = id;
    }
    public LocalDate getFechaPub() {
       
        return fechaPub;
    }
    public void setFechaPub(LocalDate fechaPub) {
       
        this.fechaPub = fechaPub;
    }
    public LocalDate getFechaCierre() {
        
        return fechaCierre;
    }
    public void setFechaCierre(LocalDate fechaCierre) {
       
        this.fechaCierre = fechaCierre;
    }
    public String getTitulo() {
        
        return titulo;
    }
    public void setTitulo(String titulo) {
       
        this.titulo = titulo;
    }
    public Area getArea() {
        return area;
    }
    public void setArea(Area area) {
       
        this.area = area;
    }
    public String getDescripcion() {
        
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        
        this.descripcion = descripcion;
    }
    public Integer getVacantes() {
       
        return vacantes;
    }
    public void setVacantes(Integer vacantes) {
        
        this.vacantes = vacantes;
    }

    public Oferta() {
        super();
}


    public Oferta(Integer id, LocalDate fechaPub, LocalDate fechaCierre, String titulo, Area area, String descripcion,
            Integer vacantes) {
        
                this.id = id;
        this.fechaPub = fechaPub;
        this.fechaCierre = fechaCierre;
        this.titulo = titulo;
        this.area = area;
        this.descripcion = descripcion;
        this.vacantes = vacantes;
    }
   
    

    
}
