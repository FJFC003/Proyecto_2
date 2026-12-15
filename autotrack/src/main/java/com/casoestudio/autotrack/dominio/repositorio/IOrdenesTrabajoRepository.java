package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.OrdenesTrabajo;

public interface IOrdenesTrabajoRepository {
	
	OrdenesTrabajo guardar (OrdenesTrabajo nuevoOrdenesTrabajo);
	Optional<OrdenesTrabajo> buscarPorId(int id);
	List<OrdenesTrabajo> listarTodo();
	void eliminar(int id);

}
