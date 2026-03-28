package Encapsulacion;

public class ejercicio1 {
	
	private String  nombre;
	private String apellido;
	private int edad;
	
	
	public ejercicio1(String nombre, String apellido, int edad) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
	}
	
	
public String mostrar() {
	
	 return "El nombre es " + nombre + " el apellido es " + apellido + " y la edad es " + edad;
	
	
	
}
	
	
}
