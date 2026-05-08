
package com.gus.springBootCliVete.dto;

import com.gus.springBootCliVete.model.Mascota;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class DuenioMascotaDTO {
    
 
    private String nombre_duenio;
    private String apellido_duenio;
    private List <Mascota> listaMascota;

    public DuenioMascotaDTO() {
    }

    public DuenioMascotaDTO(String nombre_duenio, String apellido_duenio, List<Mascota> listaMascota) {
        this.nombre_duenio = nombre_duenio;
        this.apellido_duenio = apellido_duenio;
        this.listaMascota = listaMascota;
    }
    
    
 
    
    
    
    
    
    
}
