import java.util.Scanner;
public class turnos{
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in);
      
      System.out.print("Em que turno voce estuda?\nDigite M-Matutino ou V-Vespertino ou N- Noturno:");
      String turno = en.next();
      
      switch(turno.toUpperCase()){
    	  case "M":
    		 System.out.print("Bom dia!"); 
          break;
    	  case "V":
    		 System.out.print("Boa tarde!");
          break;
    	  case "N":
    		 System.out.print("Boa noite!");
    	  break;
          }    
      en.close();
  }
}
