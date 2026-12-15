package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.Clientes;

public interface IClientesRepository {
	
	Clientes guardar(Clientes nuevoClientes);
	Optional<Clientes> buscarPorId(int id);
	List<Clientes> listarTodo();
	void eliminar(int id);
	
}
