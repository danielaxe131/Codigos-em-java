import java.util.Scanner;
public class teste2{
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in);
      
      int[] num = new int[3];
      
      for (int n = 0; n < num.length; n++) {
    	 System.out.print("Digite o º"+(n+1)+" numero: "); 
    	  num[n] = en.nextInt();
      }
      
       int maior=num[0]; 
       int menor=num[0];
      
      for (int n = 1; n < num.length; n++) {
    	   if (num[n]>maior) {
    		   maior=num[n];
    	   } else if (num[n]<menor) {
    		   menor=num[n];
    	   }
      }
      System.out.print("\nMenor: "+menor+"\nMaior: "+maior);
 en.close();
  }
}
