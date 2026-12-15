package com.casoestudio.autotrack.dominio.entidades;

import java.util.Date;

public class OrdenesTrabajo {
	
	private int id;
	private String codigoOrden;
	private Date fechaIngreso;
	private Date fechaEntregaEstimada;
	private Date fechaEntregaReal;
	private String motivoIngreso;
	private String diagnostico;
	private double totalEstmado;
	private boolean estado;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCodigoOrden() {
		return codigoOrden;
	}
	public void setCodigoOrden(String codigoOrden) {
		this.codigoOrden = codigoOrden;
	}
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public Date getFechaEntregaEstimada() {
		return fechaEntregaEstimada;
	}
	public void setFechaEntregaEstimada(Date fechaEntregaEstimada) {
		this.fechaEntregaEstimada = fechaEntregaEstimada;
	}
	public Date getFechaEntregaReal() {
		return fechaEntregaReal;
	}
	public void setFechaEntregaReal(Date fechaEntregaReal) {
		this.fechaEntregaReal = fechaEntregaReal;
	}
	public String getMotivoIngreso() {
		return motivoIngreso;
	}
	public void setMotivoIngreso(String motivoIngreso) {
		this.motivoIngreso = motivoIngreso;
	}
	public String getDiagnostico() {
		return diagnostico;
	}
	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}
	public double getTotalEstmado() {
		return totalEstmado;
	}
	public void setTotalEstmado(double totalEstmado) {
		this.totalEstmado = totalEstmado;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public OrdenesTrabajo() {

		// TODO Auto-generated constructor stub
	}


}
