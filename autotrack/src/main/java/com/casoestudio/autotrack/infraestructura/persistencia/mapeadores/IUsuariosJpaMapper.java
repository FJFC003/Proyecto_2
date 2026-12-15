package com.casoestudio.autotrack.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.casoestudio.autotrack.dominio.entidades.Usuarios;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.UsuariosEntity;

@Mapper(componentModel = "Spring")
public interface IUsuariosJpaMapper {
	
	Usuarios toDomain(UsuariosEntity entity);
	UsuariosEntity toEntity(Usuarios usuariosPojo);
	
}
