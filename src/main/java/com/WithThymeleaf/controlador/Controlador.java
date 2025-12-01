package com.WithThymeleaf.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.WithThymeleaf.entidad.Producto;

@Controller
public class Controlador {
	
	private Servicio servicio;
	
	public Controlador(Servicio servicio) {
		this.servicio = servicio;
	}
	
	@GetMapping("/saluda")
	public String Saluda(@RequestParam(required = false, defaultValue="test")String name, Model model) {
		model.addAttribute("name", name);
		return "saludo";
	}
	
	@GetMapping("/productos")
	public String listado(Model model) {
		model.addAttribute("listaProductos", servicio.obtenerProductos());
		return "lista";
	}
	
	@GetMapping("/productos/{id}")
	public String vistaProducto(@PathVariable int id, Model model) {
		Producto producto = servicio.obtenerProductoPorId(id);
		model.addAttribute("producto", producto);
		
		return "vistaProducto";
	}
	
	@GetMapping("/form")
	public String formulario(Model model){
		model.addAttribute("producto", new Producto());
		return "formulario";
	}
	
	@PostMapping("/form")
	public String formularioPost(Model model, Producto producto) {
		System.out.println(producto.toString());
		servicio.agregarProducto(producto);
		return "vistaProducto";
	}
}
