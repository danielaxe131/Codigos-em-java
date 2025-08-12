import java.util.Scanner;
public class mediacomletras {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      	System.out.print("digite sua primeira nota: ");
      	 double nota_1= en.nextDouble();
      	System.out.print("digite sua segunda nota: ");
      	 double nota_2= en.nextDouble();
      	 double media = ((nota_1+nota_2)/2); 
      	
      	 String conceito ="";
      	 
      	 
      	 if (media<4) {
      	  conceito = "E";  
      	 }else if (media>=4 && media <6){
      	  conceito = "D"; 
      	 }else if(media >=6 && media <7.5) {
      	  conceito = "C";
      	 }else if (media>=7.5 && media <9.0){
          conceito = "B";  
         }else if(media >=9.0 && media <=10) {
          conceito = "A"; 
         }
      	  if (media >=6 && media <= 10) { 
 	     System.out.print("\nSituação: Aprovado\nNota 1: "+nota_1+"\nNota 2: "+nota_2+"\nMedia: "+media+"\nConceito: "+conceito);
      	  } else {
      		System.out.print("\nSituação: Reprovado\nNota 1: "+nota_1+"\nNota 2: "+nota_2+"\nMedia: "+media+"\nConceito: "+conceito);	  
      	  }
      en.close();
  }
}
