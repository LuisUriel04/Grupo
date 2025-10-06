package uy.edu.bios.ejemplos.obligatorio2025.modelo;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;

import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;


@Entity
@Table(name = "consultores")
public class Consultor extends Usuario {

   
    @NotNull
    @ManyToOne(optional=false)

    private Cliente cliente;


   
    public Consultor() {
        super();
    }

    public Consultor(String usuario, String password,Cliente cliente) {
        super(usuario, password, true);
         this.cliente = cliente;
    }

   
  
    }




