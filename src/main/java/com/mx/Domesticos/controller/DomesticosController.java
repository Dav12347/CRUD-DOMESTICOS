package com.mx.Domesticos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.*;

import com.mx.Domesticos.dominio.Domesticos;
import com.mx.Domesticos.service.IDomesticosService;

@RestController
@RequestMapping(path = "domesticos")
public class DomesticosController {
	
	@Autowired
	IDomesticosService service;
	
	@PostMapping(path = "guardar")
	public void guardar(@RequestBody Domesticos domestico) {
		service.guardar(domestico);
	}
	@PutMapping(path = "editar")
	public void editar(@RequestBody Domesticos domestico) {
		service.editar(domestico);
	}
	
	@DeleteMapping(path = "eliminar/{id}")
	public void eliminar(@PathVariable("id") Integer idDomestico) {
		service.eliminar(idDomestico);
	}
	@GetMapping(path = "buscar/{id}")
	public Domesticos buscar(@PathVariable("id") Integer idDomestico) {
		return service.buscar(idDomestico);
	}

	@GetMapping(path = "listar")
	public List<Domesticos> listar() {
		return service.listar();
	}

	@GetMapping(path = "buscarCantidad/{cantidad}")
	public List<Domesticos> buscarPorCantidad(@PathVariable("cantidad") Integer cantidad) {
		return service.buscarPorCantidad(cantidad);
	}

	@GetMapping(path = "buscarMaterial/{material}")
	@Query("SELECT d FROM Domesticos d WHERE LOWER(d.material) = LOWER(:material)")
	public List<Domesticos> buscarPorMaterial(@PathVariable("material") String material) {
		return service.buscarPorMaterial(material);
	}

}