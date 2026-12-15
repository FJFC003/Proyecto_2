package com.casoestudio.autotrack.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.casoestudio.autotrack.infraestructura.persistencia.jpa.VehiculosEntity;

public interface IVehiculosJpaRepository extends JpaRepository <VehiculosEntity , Integer>{

}
