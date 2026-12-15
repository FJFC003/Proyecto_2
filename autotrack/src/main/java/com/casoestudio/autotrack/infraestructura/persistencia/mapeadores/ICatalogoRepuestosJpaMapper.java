package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.CatalogoRepuestos;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.CatalogoRepuestosEntity;

@Mapper(componentModel = "Spring")
public interface ICatalogoRepuestosJpaMapper {
	
	CatalogoRepuestos toDomain(CatalogoRepuestosEntity entity);
	CatalogoRepuestosEntity toEntity(CatalogoRepuestos repuestosPojo);

}
