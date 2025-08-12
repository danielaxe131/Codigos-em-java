import java.util.Scanner;
public class mediaalunos3notas {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      
      
      System.out.print("digite a primeira nota: ");
      int  nota_1 = en.nextInt(); 
      System.out.print("digite a segunda nota: ");
      int  nota_2 = en.nextInt();
      System.out.print("digite a terceira nota: ");
      int  nota_3 = en.nextInt();
      
      double media= ((nota_1+nota_2+nota_3)/3);
      if (media == 10) {
    	  System.out.print("\nAprovado com distição\nMedia: "+media); 
      }else if (media>=7) {
      	  System.out.print("\nAprovado\nMedia: "+media);  
      	 }else {
          System.out.print("\nReprovado\nMedia: "+media) 
      	}

      en.close();
  }
}
