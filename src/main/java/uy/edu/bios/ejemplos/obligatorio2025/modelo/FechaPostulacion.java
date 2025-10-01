package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "fecha_postulacion")
public class FechaPostulacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "postulante_id", nullable = false)
    @NotNull(message = "El postulante no puede ser nulo")
    private Postulante postulante;
    
    @ManyToOne
    @JoinColumn(name = "oferta_id", nullable = false)
    @NotNull(message = "La oferta no puede ser nula")
    private Oferta oferta;
    
    @Column(name = "fecha_pos", nullable = false)
    @NotNull(message = "La fecha de postulación es obligatoria")
    private LocalDateTime fechaPos;
    
    // Constructor vacío (requerido por JPA)
    public FechaPostulacion() {
    }
    
    // Constructor con parámetros
    public FechaPostulacion(Postulante postulante, Oferta oferta, LocalDateTime fechaPos) {
        this.postulante = postulante;
        this.oferta = oferta;
        this.fechaPos = fechaPos;
    }
    
    // Getters y setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Postulante getPostulante() {
        return postulante;
    }
    
    public void setPostulante(Postulante postulante) {
        this.postulante = postulante;
    }
    
    public Oferta getOferta() {
        return oferta;
    }
    
    public void setOferta(Oferta oferta) {
        this.oferta = oferta;
    }
    
    public LocalDateTime getFechaPos() {
        return fechaPos;
    }
    
    public void setFechaPos(LocalDateTime fechaPos) {
        this.fechaPos = fechaPos;
    }
}