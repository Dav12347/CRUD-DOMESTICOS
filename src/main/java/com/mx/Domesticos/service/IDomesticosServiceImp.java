package com.mx.Domesticos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mx.Domesticos.dao.IDomesticosDao;
import com.mx.Domesticos.dominio.Domesticos;


//indica que tiene logica de negocio
@Service
public class IDomesticosServiceImp implements IDomesticosService {
	
	//inyeccion autonmatica del dao o paquete dao
	@Autowired
	IDomesticosDao dao;
	
//guardamos nuevo registro
	@Override
	public Domesticos guardar(Domesticos d) {
		return dao.save(d);
	}

	@Override
	public Domesticos editar(Domesticos d) {
		return dao.save(d);
	}
////busca por id
	@Override
	public Domesticos buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	//elimina por id
	@Override
	public void eliminar(int id) {
           dao.deleteById(id);		
	}

	//finall list todos los registros existentes
	@Override
	public List<Domesticos> listar() {
		return dao.findAll();
	}

	@Override
	public List<Domesticos> buscarPorCantidad(Integer cantidad) {
		return dao.findByCantidad(cantidad);
	}

	@Override
	public List<Domesticos> buscarPorMaterial(String material) {
		// TODO Auto-generated method stub
		return null;
	}
	

}
