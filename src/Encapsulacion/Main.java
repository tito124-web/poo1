package Encapsulacion;

import java.util.Scanner;

public class Main {
static Scanner scanner = new Scanner(System.in);
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		
		int opcion;

        do {
           
            System.out.println("1. Personas");
            System.out.println("2. Rectangulo");
            System.out.println("3. Producto con descuento");
            System.out.println("4. Cuenta bancaria");
            System.out.println("5. Libros");
            System.out.println("6. Calculadora");
            System.out.println("7. Fechas");
            System.out.println("8. Salir");
            
            System.out.print("Elige una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    ejercicio1();
                    pausa();
                    break;
                case 2:
                    ejercicio2();
                    pausa();
                    break;
                case 3:
                    ejercico3();
                    pausa();
                    break;
                case 4:
                    ejercicio4();
                    pausa();
                    break;
                case 5:
                    ejercicio5();
                    pausa();
                    break;
                case 6:
                    ejercico6();
                    pausa();
                    break;
                case 7:
                    ejercicio7();
                    pausa();
                    break;
                case 8:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion no valida. Intenta de nuevo.");
                    pausa();
            }

        } while (opcion != 8);

        scanner.close();

		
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

        
        calc.setNum2(0);
        calc.divi();
		
		
		
		
		
	}
	
	public static void ejercicio7() {
		
		ejercicio7 ejem1 = new ejercicio7(13,5,2007);
		ejercicio7 ejem2 = new ejercicio7(7,4,2003);
		ejercicio7 ejem3 = new ejercicio7(15,2,2006);
		
		
		System.out.println("la fecha es " + ejem1.toString() + ejem1.esValida());
		System.out.println("la fecha es " + ejem2.toString() + ejem2.esValida());
		System.out.println("la fecha es " + ejem3.toString() + ejem3.esValida());
		
		
	}
	
	public static void pausa() {
		
		System.out.println("preciona cualquier tecla");
		scanner.nextLine();
		
	}
	
	
}
