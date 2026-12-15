package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.DetalleOrden;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.DetalleOrdenEntity;

@Mapper(componentModel = "Spring")
public interface IDetalleOrdenJpaMapper {
	
	DetalleOrden toDomain(DetalleOrdenEntity entity);
	DetalleOrdenEntity toEntity(DetalleOrden detalleOrdenPojo);

}
