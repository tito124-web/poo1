package Encapsulacion;

public class ejercicio7 {

	 private int dia;
	 private int mes;
	 private int año;
	
	 public ejercicio7(int dia, int mes, int año) {
		super();
		this.dia = dia;
		this.mes = mes;
		this.año = año;
	}
	 public int getDia() {
		 return dia;
	 }
	 public void setDia(int dia) {
		 if (dia >= 1 && dia <= 31) this.dia = dia;
	        else System.out.println("Día inválido: " + dia);
	 }
	 public int getMes() {
		 return mes;
	 }
	 public void setMes(int mes) {
		 if (mes >= 1 && mes <= 12) this.mes = mes;
	        else System.out.println("Mes inválido: " + mes);}
	 public int getAño() {
		 return año;
	 }
	 public void setAño(int año) {
		 if (año > 0) this.año = año;
	        else System.out.println("Año inválido: " + año);
	 }
	 
	  public boolean esValida() {
	        return (dia  >= 1 && dia  <= 31)
	            && (mes  >= 1 && mes  <= 12)
	            && (año >  0);
	    }
	 
	  public String toString() {
	        return getDia() + "/" + getMes() + "/" + getAño();
	    }
	 
	 
}
