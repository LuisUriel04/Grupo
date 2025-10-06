package uy.edu.bios.ejemplos.obligatorio2025.modelo;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;

import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;



@Entity
@Table(name = "consultores")
public class Consultor extends Usuario {

    @OneToMany(mappedBy = "consultor")
    private List<Cliente> clientes = new ArrayList<>();
    
    public Consultor() {
        super();
    }

    public Consultor(String usuario, String password) { 
        super(usuario, password, true);
    }
    
    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }
}


