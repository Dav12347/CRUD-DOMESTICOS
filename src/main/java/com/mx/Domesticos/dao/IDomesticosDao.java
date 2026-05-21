package com.mx.Domesticos.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Domesticos.dominio.Domesticos;

public interface IDomesticosDao extends JpaRepository<Domesticos, Integer> {

    List<Domesticos> findByCantidad(Integer cantidad);

    List<Domesticos> findByMaterial(String material);

}