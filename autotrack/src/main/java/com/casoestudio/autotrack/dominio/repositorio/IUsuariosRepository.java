package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.Usuarios;

public interface IUsuariosRepository {
	
	Usuarios guardar(Usuarios nuevoUsuarios);
	Optional<Usuarios> buscarPorId(int id);
	List<Usuarios> listarTodos();
	void eliminar(int id);

}
