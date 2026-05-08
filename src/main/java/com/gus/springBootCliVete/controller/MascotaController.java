
package com.gus.springBootCliVete.controller;

import com.gus.springBootCliVete.model.Mascota;
import com.gus.springBootCliVete.service.IMascotaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MascotaController {
    
    @Autowired
    private IMascotaService mascoServ;
    
    
    ///para el punto 1. Post Crear Mascota
    
    
    @PostMapping("/mascota/crear")
    public String crearMascota (@RequestBody Mascota masco){
        
        mascoServ.saveMascota(masco);
    
    return "Mascota creada Correctamente";
    }
    
    
    ///3 Get Listado Perro Caniche
    @GetMapping ("/mascota/traerCaniche")
    public List<Mascota> traerCaniches (){
        
    return mascoServ.getMascotaPerroCaniche();
    }
    
    
        
    
    
    
    
    
}
