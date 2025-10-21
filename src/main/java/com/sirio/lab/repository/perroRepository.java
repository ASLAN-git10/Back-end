package com.sirio.lab.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sirio.lab.model.perro;

@Repository
public interface perroRepository extends JpaRepository<perro,String>{
    
}
