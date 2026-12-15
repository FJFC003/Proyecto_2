package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.Vehiculos;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.VehiculosEntity;

@Mapper(componentModel = "Spring")
public interface IVehiculosJpaMapper {
	
	Vehiculos toDomain(VehiculosEntity entity);
	VehiculosEntity toEntity(Vehiculos vehiculosPojo);

}
