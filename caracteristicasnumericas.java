import java.util.Scanner;

public class caaracteristicasnumericas {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("Qual o valor de um dos lados do quadrado:");
	  double lado = en.nextDouble();
	  double area_quadrado = (lado*lado);
	  
	  System.out.print("a area do quadrado é: " +area_quadrado);
	 en.close(); 
  }
  
}

