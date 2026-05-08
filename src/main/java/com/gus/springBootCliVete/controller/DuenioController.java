
package com.gus.springBootCliVete.controller;

import com.gus.springBootCliVete.dto.DuenioMascotaDTO;
import com.gus.springBootCliVete.model.Duenio;
import com.gus.springBootCliVete.service.IDuenioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DuenioController {
    
    @Autowired
    private IDuenioService duenioServ;
    
    
    ///2 crear duenio Post
    
    @PostMapping ("duenio/crear")
    public String crearDuenio(@RequestBody Duenio due){
        
        duenioServ.saveDuenio(due);
    
     return "Creado dueño Correctamente";
    }
    
    
    //4 Get Listado Dueno y Mascotas
    
    @GetMapping ("duenio/lista")
    public List <DuenioMascotaDTO> traerLista(){
    
    return duenioServ.mascotaPorPerro();
    }
    
    
    
    
    
    
    
}
