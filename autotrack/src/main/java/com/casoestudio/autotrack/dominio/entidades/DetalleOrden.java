package com.casoestudio.autotrack.dominio.entidades;

public class DetalleOrden {
	
	private int id;
	private int cantidad;
	private double precioAplicado;
	private double subtotal;
	private boolean estado;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public double getPrecioAplicado() {
		return precioAplicado;
	}
	public void setPrecioAplicado(double precioAplicado) {
		this.precioAplicado = precioAplicado;
	}
	public double getSubtotal() {
		return subtotal;
	}
	public void setSubtotal(double subtotal) {
		this.subtotal = subtotal;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public DetalleOrden() {

		// TODO Auto-generated constructor stub
	}
	

}
