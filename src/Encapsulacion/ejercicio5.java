package Encapsulacion;

public class ejercicio5 {

	private String titular;
	private String autor;
	private int paginas;
	public ejercicio5(String titular, String autor, int paguinas) {
		super();
		this.titular = titular;
		this.autor = autor;
		this.paginas = paguinas;
	}
	
	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		this.paginas = paginas;
	}

	public boolean eslargo() {
		if ( paginas > 300) return true;
		else return false;
		
		
	}
}
 