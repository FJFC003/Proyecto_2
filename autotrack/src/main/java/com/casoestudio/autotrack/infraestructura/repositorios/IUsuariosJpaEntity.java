package com.casoestudio.autotrack.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.casoestudio.autotrack.infraestructura.persistencia.jpa.RolEntity;

public interface IUsuariosJpaEntity extends JpaRepository <RolEntity , Integer>{

}
