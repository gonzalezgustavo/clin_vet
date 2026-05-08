
package com.gus.springBootCliVete.service;

import com.gus.springBootCliVete.model.Mascota;
import com.gus.springBootCliVete.repository.IMascotaRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class MascotaService implements IMascotaService {
    
    //hacemos la inyeccion del repo
    
    @Autowired
    private IMascotaRepository mascoRepo;

    @Override
    public List<Mascota> getMascotas() {
       return mascoRepo.findAll();
    }

    @Override
    public void saveMascota(Mascota masco) {
        mascoRepo.save(masco);
    }

    @Override
    public void deleteMascota(Long id) {
    
        mascoRepo.deleteById(id);
    }

    @Override
    public Mascota findMascota(Long id) {
        
        return mascoRepo.findById(id).orElse(null);
    
    }

    @Override
    public void editMascota(Mascota masco) {
    
        mascoRepo.save(masco);
    }

    @Override
    public List<Mascota> getMascotaPerroCaniche() {
  
        //Traer Perro Caniches
        String textoComparar1="Perro";
        String textoComparar2="Caniche";
        
        List <Mascota> listaMascotas =new ArrayList<Mascota>();
        List <Mascota> listaMascotas1 =new ArrayList<Mascota>();
        
        listaMascotas=mascoRepo.findAll();
        
        for (Mascota mas : listaMascotas) {
           
          if (textoComparar1.equals(mas.getEspecie()) && textoComparar2.equals(mas.getRaza())) {
                 listaMascotas1.add(mas); //
            }
        }
        
        return listaMascotas1;
    }
    
}
