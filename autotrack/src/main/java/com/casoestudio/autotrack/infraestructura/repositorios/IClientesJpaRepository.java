package com.casoestudio.autotrack.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.casoestudio.autotrack.infraestructura.persistencia.jpa.ClientesEntity;

public interface IClientesJpaRepository extends JpaRepository <ClientesEntity , Integer>{

}
