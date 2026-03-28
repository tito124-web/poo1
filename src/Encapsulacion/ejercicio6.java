package Encapsulacion;

public class ejercicio6 {
	
	private int num1;
	private int num2;
	public ejercicio6(int num1, int num2) {
		super();
		this.num1 = num1;
		this.num2 = num2;
	}
	public int getNum1() {
		return num1;
	}
	public void setNum1(int num1) {
		this.num1 = num1;
	}
	public int getNum2() {
		return num2;
	}
	public void setNum2(int num2) {
		this.num2 = num2;
	}
	
	public int suma() {
		
		return num1 + num2;
		
		
	}
	
	public int resta() {
		return num1 - num2;
		
	}
	
	public int multi() {
		return num1 * num2;
	}
	public double divi() {
		if (num2 == 0 ) {System.out.println("El numero no puede ser 0");
		return 0;}
		 return num1 / num2;
		
		
	}
	
	
	
	
	

}
