
package com.gus.springBootCliVete.repository;

import com.gus.springBootCliVete.model.Duenio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface IDuenioRepository extends JpaRepository <Duenio,Long>  {
    
}
