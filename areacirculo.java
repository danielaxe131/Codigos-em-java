import java.util.Scanner;

public class areacirculo {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("qual o valor do raio?");
	  double pi = (3.14);
	  double raio = en.nextDouble();
	  double raio_quadrado = (raio*raio);
	  double area_circulo = (pi * raio_quadrado);
	  
	  System.out.print("a area do circulo é  " +area_circulo);
      en.close();	  
  }
  
}
