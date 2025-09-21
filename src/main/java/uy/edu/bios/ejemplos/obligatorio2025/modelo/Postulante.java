package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDate;


public class Postulante extends Usuario {
    

    private String ci;
    private String nombreComp;
    private LocalDate fechaNac;
    private String departamento;
   
   
   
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
    public Postulante(String usuario, String password, String ci, String nombreComp, LocalDate fechaNac,
            String departamento) {
        
        
                super(usuario, password);
        this.ci = ci;
        this.nombreComp = nombreComp;
        this.fechaNac = fechaNac;
        this.departamento = departamento;
    }




}

    
   
   
   