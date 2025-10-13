package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany; 





@Entity
@Table(name="usuarios")

@Inheritance(strategy = InheritanceType.JOINED)
//@DiscriminatorColumn(name = "tipo_usuario") 
 
 public class Usuario {


   @Id 
   @NotBlank
   @Size(max=20)
private String usuario;
    
     @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String password;
   
       
       @Transient // No se mapea a la base de datos
    private String repetirPass;

     private boolean activo;

    @ManyToMany
    @JoinTable(joinColumns = { @JoinColumn(name = "usuario_nombre_usuario") }, inverseJoinColumns = { @JoinColumn(name = "rol_nombre_rol") })
        private Set<Rol> roles = new HashSet<>(); 

   
    public String getUsuario() {
       
        return usuario;
    }
    public void setUsuario(String usuario) {
       
        this.usuario = usuario;
    }
    public String getPassword() {
        
        return password;
    }
    public void setPassword(String password) {
       
        this.password = password;
    }
   

public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Set<Rol> getRoles() {
        return this.roles;
    }
 public String getRepetirPass() {
        return repetirPass;
    }
 
    public void setRepetirPass(String repetirPass) {
        this.repetirPass = repetirPass;
    }


    public Usuario() { 
    
}
    public Usuario(@NotBlank @Size(max = 20) String usuario, @NotBlank @Size(max = 100) String password,
            boolean activo) {
        this.usuario = usuario;
        this.password = password;
        this.activo = activo;
    
       roles = new HashSet<>();
    
    }
    


    
    
    
}
