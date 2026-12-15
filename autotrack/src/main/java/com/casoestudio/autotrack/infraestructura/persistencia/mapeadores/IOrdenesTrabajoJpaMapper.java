package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.OrdenesTrabajo;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.OrdenesTrabajoEntity;

@Mapper(componentModel = "Spring")
public interface IOrdenesTrabajoJpaMapper {
	
	OrdenesTrabajo toDomain(OrdenesTrabajoEntity entity);
	OrdenesTrabajoEntity toEntity(OrdenesTrabajo trabajoPojo);

}
