package com.casoestudio.autotrack.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.casoestudio.autotrack.dominio.entidades.CatalogoRepuestos;
import com.casoestudio.autotrack.dominio.repositorio.ICatalogoRepuestosRepository;
import com.casoestudio.autotrack.infraestructura.persistencia.jpa.CatalogoRepuestosEntity;
import com.casoestudio.autotrack.infraestructura.persistencia.mapeadores.ICatalogoRepuestosJpaMapper;
import com.casoestudio.autotrack.infraestructura.repositorios.ICatalogoRepuestosJpaRepository;

public class CatalogoRepuestosRepositoryImpl implements ICatalogoRepuestosRepository{
	
	private final ICatalogoRepuestosJpaRepository jpaRepository;
	private final ICatalogoRepuestosJpaMapper entityMapper;

	public CatalogoRepuestosRepositoryImpl(ICatalogoRepuestosJpaRepository jpaRepository,
			ICatalogoRepuestosJpaMapper entityMapper) {
		super();
		this.jpaRepository = jpaRepository;
		this.entityMapper = entityMapper;
	}

	@Override
	public CatalogoRepuestos guardar(CatalogoRepuestos nuevoCatalogoRepuestos) {
		CatalogoRepuestosEntity entity = entityMapper.toEntity(nuevoCatalogoRepuestos);
		CatalogoRepuestosEntity guardar = jpaRepository.save(entity);
		return entityMapper.toDomain(guardar);
	}

	@Override
	public Optional<CatalogoRepuestos> buscarPorId(int id) {
		// TODO Auto-generated method stub
		return jpaRepository.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<CatalogoRepuestos> listarTodo() {
		// TODO Auto-generated method stub
		return jpaRepository.findAll().stream().map(entityMapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		// TODO Auto-generated method stub
		jpaRepository.deleteById(id);
	}

}
