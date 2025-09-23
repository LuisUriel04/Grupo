package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import io.micrometer.common.lang.NonNull;

public class Cliente extends Usuario{
    

   @NotNull
   //@Size(min=8,max=8)
   
    private long rut;
    
     @NonNull
    private String nombre;
    
    private String url;
    
    
    public long getRut() {
       
        return rut;
    }
    public void setRut(long rut) {
        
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
    public Cliente(String usuario, String password, long rut, String nombre, String url) {
        
        super(usuario, password);
        this.rut = rut;
        this.nombre = nombre;
        this.url = url;
    }
   
   
    
    


}


