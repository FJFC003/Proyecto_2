package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.Clientes;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.ClientesEntity;

@Mapper(componentModel = "Spring")
public interface IClientesJpaMapper {
	
	Clientes toDomain(ClientesEntity entity);
	ClientesEntity toEntity(Clientes clientesPojo);

}
