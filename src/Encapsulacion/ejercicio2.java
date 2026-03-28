package Encapsulacion;

public class ejercicio2 {
	
 private int base;
 private int altura;
 
 public ejercicio2(int base, int altura) {
	super();
	this.base = base;
	this.altura = altura;
 }
 
 public int Area() {
	 return base * altura;
	 
 }
 
 public int Perimetro() {
	 return 2*(base + altura);
 }

 
 
 
 
}
