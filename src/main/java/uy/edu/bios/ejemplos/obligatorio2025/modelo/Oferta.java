package uy.edu.bios.ejemplos.obligatorio2025.modelo;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "ofertas")
public class Oferta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  
    private Integer id;
   
   
    @Column(nullable = false)
    private LocalDate fechaPub;
    
    @NotNull
    @FutureOrPresent(message = "La fecha de cierre debe ser hoy o en el futuro.")
    @Column(nullable = false)
    private LocalDate fechaCierre;
    
    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, length = 30)
    private String titulo;
   
    @ManyToOne 
    @NotNull
    @JoinColumn(name = "area_nombre", referencedColumnName = "nombre", nullable = false) 
    private Area area;
   
   @NotBlank
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String descripcion;
    
    @Min(value = 1, message = "El número de vacantes debe ser al menos 1.")
    private Integer vacantes;
    
    @OneToMany(mappedBy = "oferta", cascade = CascadeType.ALL)
    private List<Postulacion> postulaciones = new ArrayList<>();

    
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

   
    public Oferta() {
        super();
    }

    public Oferta(Integer id, LocalDate fechaPub, LocalDate fechaCierre, String titulo, Area area, 
                  String descripcion, Integer vacantes) {
        this.id = id;
        this.fechaPub = fechaPub;
        this.fechaCierre = fechaCierre;
        this.titulo = titulo;
        this.area = area;
        this.descripcion = descripcion;
        this.vacantes = vacantes;
    }

    
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public LocalDate getFechaPub() { return fechaPub; }
    public void setFechaPub(LocalDate fechaPub) { this.fechaPub = fechaPub; }

    public LocalDate getFechaCierre() { return fechaCierre; }
    public void setFechaCierre(LocalDate fechaCierre) { this.fechaCierre = fechaCierre; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Area getArea() { return area; }
    public void setArea(Area area) { this.area = area; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getVacantes() { return vacantes; }
    public void setVacantes(Integer vacantes) { this.vacantes = vacantes; }

    public List<Postulacion> getPostulaciones() { return postulaciones; }
    public void setPostulaciones(List<Postulacion> postulaciones) { this.postulaciones = postulaciones; }

    
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}
