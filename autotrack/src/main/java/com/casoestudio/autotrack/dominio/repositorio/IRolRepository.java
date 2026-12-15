package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.Rol;

public interface IRolRepository {
	
	Rol guardar(Rol nuevoRol);
	Optional<Rol> buscarPorId(int id);
	List<Rol> listarTodo();
	void eliminar(int id);

}
