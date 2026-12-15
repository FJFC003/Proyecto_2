package com.casoestudio.autotrack.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Orden de trabajo")
public class OrdenesTrabajoEntity implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String codigoOrden;
	private Date fechaIngreso;
	private Date fechaEntregaEstimada;
	private Date fechaEntregaReal;
	private String motivoIngreso;
	private String diagnostico;
	private double totalEstmado;
	private boolean estado;

}
