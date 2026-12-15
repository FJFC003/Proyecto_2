package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.Vehiculos;

public interface IVehiculosRepository {
	
	Vehiculos guardar(Vehiculos nuevoVehiculos);
	Optional<Vehiculos> buscarPorId(int id);
	List<Vehiculos> listarTodos();
	void eliminar(int id);

}
