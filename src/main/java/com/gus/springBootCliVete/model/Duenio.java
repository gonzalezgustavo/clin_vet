
package com.gus.springBootCliVete.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;
import lombok.Getter;
import lombok.Setter;


@Getter @Setter
@Entity
public class Duenio {
    
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id_duenio;
    private Long dni;
    private String nombre;
    private String apellido;
    private Long celular;
    
    @OneToMany (mappedBy="duenio")
    private List <Mascota> listaMascotas;

    public Duenio() {
    }

    public Duenio(Long id_duenio, Long dni, String nombre, String apellido, Long celular, List<Mascota> listaMascotas) {
        this.id_duenio = id_duenio;
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.celular = celular;
        this.listaMascotas = listaMascotas;
    }
    
    


    
    
    
    
    
    
}
