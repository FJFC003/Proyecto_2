package com.casoestudio.autotrack.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.casoestudio.autotrack.infraestructura.persistencia.jpa.DetalleOrdenEntity;

public interface IDetalleOrdenJpaRepository extends JpaRepository <DetalleOrdenEntity , Integer>{

}
