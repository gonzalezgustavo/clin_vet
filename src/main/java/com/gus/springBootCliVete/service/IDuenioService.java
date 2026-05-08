
package com.gus.springBootCliVete.service;

import com.gus.springBootCliVete.dto.DuenioMascotaDTO;
import com.gus.springBootCliVete.model.Duenio;
import java.util.List;
 



public interface IDuenioService {
    
    
        public List<Duenio> getDuenio();

  
    public void saveDuenio(Duenio duenio);

   
    public void deleteDuenio(Long id);

    
    public Duenio findDuenio(Long id);

    public void editDuenio(Duenio duenio);

    public List <DuenioMascotaDTO> mascotaPorPerro();

   
    
}
