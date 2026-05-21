package com.mx.Domesticos.service;

import java.util.List;

import com.mx.Domesticos.dominio.Domesticos;

public interface IDomesticosService {
	
	
	
		Domesticos guardar(Domesticos d);
	
		Domesticos editar(Domesticos d);
	//siempre o casi siempre ocupamos este codigo para buscar un elemento 
	//busca con su id de tipo entero 
		Domesticos buscar(int id);
		
	    void eliminar(int id);
	    
	    List<Domesticos> listar();
	
	    //buscar por cantidad
	    public List<Domesticos> buscarPorCantidad(Integer cantidad);
	    
	    //buscar por material
	    
	    public List<Domesticos> buscarPorMaterial(String material);
	
	

}
