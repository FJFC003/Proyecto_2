package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.Rol;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.RolEntity;

@Mapper(componentModel = "Spring")
public interface IRolJpaMapper {
	
	Rol toDomain(RolEntity entity);
	RolEntity toEntity(Rol rolPojo);

}
