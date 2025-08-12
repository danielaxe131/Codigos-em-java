import java.util.Scanner;

public class media {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("informe um numero:");
	  float num = en.nextFloat();
	  System.out.print("informe outro numero:");
	  float num_2 = en.nextFloat();
	  System.out.print("informe outro numero:");
	  float num_3 = en.nextFloat();
	  System.out.print("informe outro numero:");
	  float num_4 = en.nextFloat();
	  
	  float media = ((num+num_2+num_3+num_4)/4);
	  
	  System.out.print("A media dos numeros informados é = " +media);
	 en.close(); 
  }
  
}
