package Encapsulacion;

public class ejercicio4 {
	private String titular;
	private double saldo;
	
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
	if (saldo < 1.0) {System.out.println("no se permiten numeros negativos");}
			
		else this.saldo = saldo;
	}
	
	
	public double depositar(double monto) {
		if (monto < 1.0) {System.out.println("no se permiten numeros negativos");}
		
		
		 return saldo + monto;
		
		
		
		
	}
	
	public double retirar(double monto) {
		return saldo - monto;
	

}
}
