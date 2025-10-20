package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.util.ArrayList;
import java.util.List;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
@Table(name = "areas")
public class Area {

  @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



@NotBlank
    @Size(max=30)
    @Column(nullable = false, length = 30, unique = true)
    private String nombre;

    @OneToMany(mappedBy = "area") 
   private List<Oferta> ofertas = new ArrayList<>();
    

    

   public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Oferta> getOfertas() {
        return ofertas;
    }

    public void setOfertas(List<Oferta> ofertas) {
        this.ofertas = ofertas;
    }

    
    public Area() {}

    public Area(String nombre) {
        this.nombre = nombre;
    }
}
