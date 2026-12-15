package com.casoestudio.autotrack.dominio.repositorio;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.CatalogoRepuestos;

public interface ICatalogoRepuestosRepository {
	
	CatalogoRepuestos guardar(CatalogoRepuestos nuevoCatalogoRepuestos);
	Optional<CatalogoRepuestos> buscarPorId(int id);
	List<CatalogoRepuestos> listarTodo();
	void eliminar(int id);

}
