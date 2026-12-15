package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.DetalleOrden;

public interface IDetalleOrdenRepository {
	
	DetalleOrden guardar(DetalleOrden nuevoDetalleOrden);
	Optional<DetalleOrden> buscarPorId(int id);
	List<DetalleOrden> listarTodo();
	void eliminar(int id);

}
