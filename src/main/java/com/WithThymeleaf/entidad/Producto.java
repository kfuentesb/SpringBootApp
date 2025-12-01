package com.WithThymeleaf.entidad;

public class Producto {

	private String nombre, categoria;
	private int precio, id;
	
	public Producto() {}
	
	public Producto(String nombre, int precio, String categoria) {
		this.nombre = nombre;
		this.precio	= precio;
		this.categoria = categoria;
		
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCategoria() {
		return categoria;
	}

	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public int getPrecio() {
		return precio;
	}

	public void setPrecio(int precio) {
		this.precio = precio;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	

}
