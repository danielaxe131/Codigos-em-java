import java.util.Scanner;

public class bissexto {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("digite o ano:");
	  int ano= en.nextInt();
	  if ((ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0 ) {
	  System.out.print("O ano "+ano+" é bisexto!");	  	  
	  } else {
	  System.out.print("o ano "+ano+" não é bisexto");  
	  }
	 
	  en.close();

  } 
}
