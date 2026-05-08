
package com.gus.springBootCliVete.service;

import com.gus.springBootCliVete.dto.DuenioMascotaDTO;
import com.gus.springBootCliVete.model.Duenio;
import com.gus.springBootCliVete.repository.IDuenioRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DuenioService implements IDuenioService {
    
    @Autowired
    private IDuenioRepository duenioRepo;
 

    @Override
    public List<Duenio> getDuenio() {
        return duenioRepo.findAll();
    }

    @Override
    public void saveDuenio(Duenio duenio) {
        duenioRepo.save(duenio);
    }

    @Override
    public void deleteDuenio(Long id) {
        duenioRepo.deleteById(id);
    }

    @Override
    public Duenio findDuenio(Long id) {
        return duenioRepo.findById(id).orElse(null);
    }

    @Override
    public void editDuenio(Duenio duenio) {
        duenioRepo.save(duenio);
    }

    
    
    @Override
    public List <DuenioMascotaDTO> mascotaPorPerro() {
        
        ///creamos el DTO.-
        DuenioMascotaDTO dtoDuenio= new DuenioMascotaDTO();
           


        List <DuenioMascotaDTO> dmDTO= new ArrayList <DuenioMascotaDTO>();
        //traemos la lista de Duenios
        List <Duenio> duenioLista= new ArrayList <Duenio>();
        duenioLista=duenioRepo.findAll();
        
        for (Duenio dun : duenioLista) {
            
            
               dtoDuenio.setNombre_duenio(dun.getNombre());
               dtoDuenio.setApellido_duenio(dun.getApellido());
               dtoDuenio.setListaMascota(dun.getListaMascotas());

                dmDTO.add(dtoDuenio);
            }
          
               
        
        return dmDTO;  
        
    }
    
}
