package com.example;

import java.time.LocalDate;
import java.util.Objects;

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
	
	public Persona() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Persona(String nombre, String primerApellido, String segundoApellido, Genero genero,
			LocalDate fechaNacimientoDate, double estatura) {
		super();
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
		this.genero = genero;
		this.fechaNacimientoDate = fechaNacimientoDate;
		this.estatura = estatura;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPrimerApellido() {
		return primerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}

	public String getSegundoApellido() {
		return segundoApellido;
	}

	public void setSegundoApellido(String segundoApellido) {
		this.segundoApellido = segundoApellido;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public LocalDate getFechaNacimientoDate() {
		return fechaNacimientoDate;
	}

	public void setFechaNacimientoDate(LocalDate fechaNacimientoDate) {
		this.fechaNacimientoDate = fechaNacimientoDate;
	}

	public double getEstatura() {
		return estatura;
	}

	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", primerApellido=" + primerApellido + ", segundoApellido="
				+ segundoApellido + ", genero=" + genero + ", fechaNacimientoDate=" + fechaNacimientoDate
				+ ", estatura=" + estatura + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(estatura), fechaNacimientoDate, genero, nombre, primerApellido,
				segundoApellido);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Double.doubleToLongBits(estatura) == Double.doubleToLongBits(other.estatura)
				&& Objects.equals(fechaNacimientoDate, other.fechaNacimientoDate) && genero == other.genero
				&& Objects.equals(nombre, other.nombre) && Objects.equals(primerApellido, other.primerApellido)
				&& Objects.equals(segundoApellido, other.segundoApellido);
	}
	
	
	
	
}
