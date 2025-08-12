import java.util.Scanner;

public class soma {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("informe um numero:");
	  int num = en.nextInt();
	  System.out.print("informe outro numero:");
	  int num_2 = en.nextInt();
	  
	  System.out.print("A soma dos números informados é = " +(num+num_2));
	  
       en.close();  
  }
  
}
