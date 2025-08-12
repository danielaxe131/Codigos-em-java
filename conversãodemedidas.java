import java.util.Scanner;

public class conversãodemedidas {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("informe a medida em metros para conversão: ");
	  float num = en.nextFloat();
	  float convertido = (num*100);
	  
	  System.out.print("convertendo de metros para centimetros = " +convertido);
	en.close();  
  }
  
}
