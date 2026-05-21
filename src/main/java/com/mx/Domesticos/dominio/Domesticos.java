package com.mx.Domesticos.dominio;



import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "DOMESTICOS_DB1")
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Domesticos {

	
	@Id
	private Integer idDomestico;

	private String nombre;
	private String tipo;
	private Integer cantidad;
	private String material;
	private Double precio;

}