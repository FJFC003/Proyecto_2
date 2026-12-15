package com.casoestudio.autotrack.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.casoestudio.autotrack.infraestructura.persistencia.jpa.OrdenesTrabajoEntity;

public interface IOrdenesTrabajoJpaRepository extends JpaRepository <OrdenesTrabajoEntity , Integer>{

}
