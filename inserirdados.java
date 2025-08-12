import java.util.Scanner;

public class iserirdados {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("informe um numero:");
	  int num = en.nextInt();
	  System.out.print("o numero informado é:" +num);
    
	en.close();  
  }
  
}
