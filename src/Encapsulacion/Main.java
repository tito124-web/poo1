package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		ejercicio1 ();
		ejercicio2();
		ejercico3();		
		ejercicio4(); 
		ejercicio5();
		ejercico6();

	}

	public static void ejercicio1 () {
		
		ejercicio1 per1 = new ejercicio1("tito", "martinez", 18);
		ejercicio1 per2 = new ejercicio1("david", "martinez", 20);
		
		System.out.println(per1.mostrar());
		System.out.println(per2.mostrar());
	}
	
	
	public static void ejercicio2() {
		
		ejercicio2 rec1 = new ejercicio2(8,7);
		ejercicio2 rec2 = new ejercicio2(8,6);
		
		if (rec1.Area() > rec2.Area()) {System.out.println("El area del rectangulo 1 es de " + rec1.Area());}
		else {System.out.println("El area del rectangulo 2 es de " + rec2.Area());}
		
		
		
	}
	
	public static void ejercico3() {
		
		ejercicio3 produc1 = new ejercicio3();
		ejercicio3 produc2 = new ejercicio3();
		
		produc1.setNombre("Playstation");
		produc1.setCodigo("1");
		produc1.setPrecio(500);
		
		produc2.setNombre("play2");
		produc2.setCodigo("2");
	    produc2.setPrecio(900);
	    
	   
	 
	    System.out.println("Descuneto del producto 1  " + produc1.getNombre() + " es de "  +  produc1.carDescuento(18));
	    System.out.println("Descuneto del producto 2  " +  produc2.getNombre() + " es de " +  produc2.carDescuento(20));
	}
	public static  void ejercicio4() {
		ejercicio4 titu1 = new ejercicio4();
		
		titu1.setTitular("TITO");
		titu1.setSaldo(100.00);
		
		System.out.println("El saldo  de " + titu1.getTitular() + " es de " +  titu1.depositar(50.00));
		System.out.println("El saldo  de " + titu1.getTitular() +  " es de " +  titu1.retirar(10.00));
	}
	
	public static void ejercicio5() {
		
		ejercicio5 libro1 = new ejercicio5("Memorias del subsuelo", "Fiodor Dostoyevski", 301);
		ejercicio5 libro2 = new ejercicio5("Noches Blancas ", "Fiodor Dostoyevski", 200);
		ejercicio5 libro3 = new ejercicio5("Crimen y castigo ", "Fiodor Dostoyevski", 500);
		
		System.out.println("libro1 Memorias del subsuelo "  + libro1.eslargo() );
		System.out.println("libro2 Noches Blancas " + libro2.eslargo() );
		System.out.println("libro3 Crimen y castigo " + libro3.eslargo() );
	}
	
	public static void ejercico6() {
		ejercicio6 calc = new ejercicio6(10, 5);
		
		
		System.out.println("A = " + calc.getNum1());
        System.out.println("B = " + calc.getNum2());
        System.out.println("Suma:     " + calc.suma());
        System.out.println("Resta:    " + calc.resta());
        System.out.println("Producto: " + calc.multi());
        System.out.println("División: " + calc.divi());

        // Cambiar B con setter y probar división entre cero
        calc.setNum2(0);
        calc.divi();
		
		
		
		
		
	}
	
	
}
