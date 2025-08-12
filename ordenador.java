import java.util.Scanner;

public class ordenador {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	   int aux=0;
	  int[] num = new int[3]; 
       System.out.print("digite 3 numeros:");
      for (int n = 0 ;n < num.length; n++) {
       num[n]=en.nextInt(); 
        if(n<2) {
       System.out.print("digite outro numero: ");
          }
      }
       for (int n=0 ; n <num.length -1; n++ ) {
    	   for (int j=n +1; j < num.length; j++) {
    		   if (num[n]<num[j]) {
    			   aux=num[n];
    			   num[n] = num [j];
    			   num[j]= aux;
    		   }
    		   
    	   }
       }
       for (int n=0; n<3; n++){
    	   System.out.print(num[n]);
       }
       	  
	  en.close();

  } 
}
