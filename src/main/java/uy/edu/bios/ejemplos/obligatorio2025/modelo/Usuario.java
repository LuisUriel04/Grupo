package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.persistence.InheritanceType; 





@Entity
@Table(name="usuarios")

@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_usuario") 
 
 public class Usuario {

@NotNull(message = "El usuario no puede ser nulo.")
   @Id 
private String usuario;
    
     @NotNull(message = "La contraseña no puede ser nula.")
    @Size(min = 6, message = "La contraseña debe tener al menos 6 caracteres.")
    private String password;
   
   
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
   
    public Usuario() { // Constructor vacío
    
}


    public Usuario(String usuario, String password) {
        
        this.usuario = usuario;
        
        this.password = password;
    }
    
    
}
