package com.casoestudio.autotrack.dominio.entidades;

import java.util.Date;

public class Usuarios {
	
	private int id;
	private String nombre;
	private String correo;
	private String contraseniaHash;
	private Date fechaCreacion;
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
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getContraseniaHash() {
		return contraseniaHash;
	}
	public void setContraseniaHash(String contraseniaHash) {
		this.contraseniaHash = contraseniaHash;
	}
	public Date getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public Usuarios() {

		// TODO Auto-generated constructor stub
	}
	

}
