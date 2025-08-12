import java.util.Scanner;
public class mediapersonalizada {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      	System.out.print("digite sua primeira nota: ");
      	 int nota_1= en.nextInt();
      	System.out.print("digite sua segunda nota: ");
      	 int nota_2= en.nextInt();
      	 int media = ((nota_1+nota_2)/2); 
      	if (media<=3) {
      	  System.out.print("\nReprovado");  
      	 }else if (media>3 && media <=6.9){
      	  System.out.print("\nEm exame");  
      	 }else if(media >=7 && media <=10) {
      	  System.out.print("\nAprovado");  
      	}
      System.out.print("\nMedia: "+media);  	
      
      en.close();
  }
}
