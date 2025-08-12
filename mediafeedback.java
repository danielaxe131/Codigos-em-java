import java.util.Scanner;

public class mediafeedback {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("digite sua primeira nota: ");
	   int nota_1= en.nextInt();
	  System.out.print("digite sua segunda nota: ");
	   int nota_2= en.nextInt();
	    int media = ((nota_1+nota_2)/2);
	  if (media <7) {
		System.out.print("\nReprovado");  
	  }else {
		System.out.print("\nAprovado");  
	  }
       	  
	  en.close();

  } 
}
