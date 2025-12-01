package com.WithThymeleaf.controlador;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.WithThymeleaf.entidad.Producto;

@Service
public class Servicio {
	
	private int idContador = 0;
	private List<Producto> listaProductos;
	
	public Servicio() {
		listaProductos = new ArrayList<Producto>();
	}
	
	public List<Producto> obtenerProductos(){
		//String nombre, int precio, String categoria
		Producto p1 = new Producto("Pan", 1, "Alimentación");
		Producto p2 = new Producto("PC", 3000, "Componentes");
		Producto p3 = new Producto("TEST", 334, "PRUEBA");
		agregarProducto(p1);
		agregarProducto(p2);
		agregarProducto(p3);
		
		return listaProductos;
	}
	
	public void agregarProducto(Producto p) {
		idContador++;
		p.setId(idContador);
		
		listaProductos.add(p);
	}
	
	public Producto obtenerProductoPorId(int id) {
		for(Producto p : listaProductos) {
			if (p.getId() == id) {
				return p;
			}
			
		}
		return null;
	}
}
