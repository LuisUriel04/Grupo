package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "ofertas")
public class Oferta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
<<<<<<< HEAD
   
   
=======

    @NotNull
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
    @Column(nullable = false)
    private LocalDate fechaPub;

    @NotNull
    @FutureOrPresent(message = "La fecha de cierre debe ser hoy o en el futuro.")
    @Column(nullable = false)
    private LocalDate fechaCierre;
<<<<<<< HEAD
    
=======

>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
    @NotBlank
    @Size(max = 30)
    @Column(nullable = false, length = 30)
    private String titulo;

    @ManyToOne
    @NotNull
<<<<<<< HEAD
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

    
=======
    @JoinColumn(name = "area_nombre", referencedColumnName = "nombre", nullable = false)
    private Area area;

    @NotNull
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String descripcion;

    @Min(value = 1, message = "El número de vacantes debe ser al menos 1.")
    private Integer vacantes;

    @OneToMany(mappedBy = "oferta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Postulacion> postulaciones = new ArrayList<>();

>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

<<<<<<< HEAD
   
    public Oferta() {
        super();
    }

    public Oferta(Integer id, LocalDate fechaPub, LocalDate fechaCierre, String titulo, Area area, 
                  String descripcion, Integer vacantes) {
=======
    // Constructores
    public Oferta() {}

    public Oferta(Integer id, LocalDate fechaPub, LocalDate fechaCierre, String titulo,
                  Area area, String descripcion, Integer vacantes) {
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
        this.id = id;
        this.fechaPub = fechaPub;
        this.fechaCierre = fechaCierre;
        this.titulo = titulo;
        this.area = area;
        this.descripcion = descripcion;
        this.vacantes = vacantes;
    }

<<<<<<< HEAD
    
=======
    // Getters y setters
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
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

<<<<<<< HEAD
    
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
=======
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
>>>>>>> 03a910bcd582454fdc6c68f7e796591e5b602a68
}
