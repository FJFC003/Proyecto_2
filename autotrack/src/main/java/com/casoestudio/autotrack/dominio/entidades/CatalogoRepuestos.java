package com.casoestudio.autotrack.dominio.entidades;

public class CatalogoRepuestos {

    private int id;
	private String nombre;
	private String descripcion;
	private String codigoSku;
	private double precioUnitario;
	private boolean estado;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getCodigoSku() {
		return codigoSku;
	}
	public void setCodigoSku(String codigoSku) {
		this.codigoSku = codigoSku;
	}
	public double getPrecioUnitario() {
		return precioUnitario;
	}
	public void setPrecioUnitario(double precioUnitario) {
		this.precioUnitario = precioUnitario;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public CatalogoRepuestos() {

		// TODO Auto-generated constructor stub
	}

    

}
