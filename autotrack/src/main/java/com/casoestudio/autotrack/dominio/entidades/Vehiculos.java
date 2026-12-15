package com.casoestudio.autotrack.dominio.entidades;

public class Vehiculos {
	
	private int id;
	private String placa;
	private String marca;
	private String modelo;
	private String anio;
	private String color;
	private double kilometrajeActual;
	private boolean estado;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getPlaca() {
		return placa;
	}
	public void setPlaca(String placa) {
		this.placa = placa;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getAnio() {
		return anio;
	}
	public void setAnio(String anio) {
		this.anio = anio;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public double getKilometrajeActual() {
		return kilometrajeActual;
	}
	public void setKilometrajeActual(double kilometrajeActual) {
		this.kilometrajeActual = kilometrajeActual;
	}
	public boolean isEstado() {
		return estado;
	}
	public void setEstado(boolean estado) {
		this.estado = estado;
	}
	public Vehiculos() {

		// TODO Auto-generated constructor stub
	}
	

}
