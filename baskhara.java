
import java.util.Scanner;
public class baskhara {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      
      
      System.out.print("digite o valor de a: ");
      double a = en.nextDouble();
      if (a!=0) {
    	   System.out.print("digite o valor de b: ");
    	  double b = en.nextDouble();
    	   System.out.print("digite o valor de c: ");
    	  double c = en.nextDouble();
    	  double delta = (b*b) - (4*a*c);
    	    if (delta>0) {
    	    	System.out.print("\nDelta positivo possui duas raizes reais");	
    	    	 double raiz_1 = (-b + Math.sqrt(delta)) / (2 * a);
                 double raiz_2 = (-b - Math.sqrt(delta)) / (2 * a);
                System.out.println("\nRaiz 1: " +raiz_1);
                System.out.println("\nRaiz 2: " +raiz_2);
    	    }else if (delta==0) {
                System.out.println("\nDelta igual a 0 — possui apenas uma raiz real.");
                 double raiz = -b / (2 * a);
                System.out.println("\nRaiz: " + raiz);
	
    	    }else {
    	    	System.out.print("\nDelta negativo essa equação não possui raizes reais");
    	   }	
      }else {
    	  System.out.print("\nNão é equação de segundo grau, valor de = 0");
      }
      
      en.close();
  }
}
