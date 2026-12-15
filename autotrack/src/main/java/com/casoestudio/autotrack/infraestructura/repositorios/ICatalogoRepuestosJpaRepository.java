package com.casoestudio.autotrack.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.casoestudio.autotrack.infraestructura.persistencia.jpa.CatalogoRepuestosEntity;

public interface ICatalogoRepuestosJpaRepository extends JpaRepository <CatalogoRepuestosEntity , Integer>{

}
