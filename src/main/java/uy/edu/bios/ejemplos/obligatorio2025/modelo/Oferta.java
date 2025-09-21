package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDate;


public class Oferta {


    private Integer id;
    private LocalDate fechaPub;
    private LocalDate fechaCierre;
    private String titulo;
    private Area area;
    private String descripcion;
    private  Integer vacantes;
    
    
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
