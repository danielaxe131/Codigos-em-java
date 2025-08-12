import java.util.Scanner;

public class transformadornumeros {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  int num;
	  int newnum = 0;
	  System.out.print("digite um numero: ");
	  num = en.nextInt();
	  if (num%2 == 0) {
		 System.out.print("O numero "+num+" é par\n");
		 newnum=num+1;
		 System.out.print("Transformando para impar fica "+newnum);
	  } else {
		 System.out.print("O numero "+num+" é impar\n");
		 newnum=num+1;
		 System.out.print("Transformando para par fica "+newnum);
	  }
	  en.close();

  } 
}
