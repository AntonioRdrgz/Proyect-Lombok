package com.example;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class Persona {
	
	/* 
	 * Los tipos de datos pueden ser primitivos u objetos
	 * 
	 * ¿qué diferencias hay?
	 * 
	 * Los primitivos se escriben todo en letras minustulas y los objetos con la primera letra en mayuscula
	 * 
	 * Los primitivos NO tienen propiedades ni metodos, los objetos si.
	 * 
	 * Los objetos no existen, son un envoltorio de los primitivos, por lo cual siempre que sea posible,
	 * el tipo de datos debe seleccionarse como primitivo.
	 * 
	 * EXCEPTO el tipo String (No existe primitivo), todos los primitivos tienen su contraparte como Objeto.
	 */
	
	private String nombre;
	private String primerApellido;
	private String segundoApellido;
	private Genero genero;
	private LocalDate fechaNacimientoDate;
	private double estatura;
	
}