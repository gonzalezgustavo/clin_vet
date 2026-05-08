
package com.gus.springBootCliVete.service;

import com.gus.springBootCliVete.model.Mascota;
import java.util.List;


public interface IMascotaService {
    
    
    public List<Mascota> getMascotas();

  
    public void saveMascota(Mascota masco);

   
    public void deleteMascota(Long id);

    
    public Mascota findMascota(Long id);

    public void editMascota(Mascota masco);

    public List<Mascota> getMascotaPerroCaniche();
    
}
