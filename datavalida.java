import java.util.Scanner;
public class datavalida {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      
      
      System.out.print("digite data no formato dd/MM/yyyy : ");
      String data = en.next(); 
      
      if (data.matches("\\d{2}/\\d{2}/\\d{4}")) {
          System.out.println("Data valida com o formato");
          System.out.print("Data: "+data);
      } else {
          System.out.println("Formato inválido");
      }
     
      en.close();
  }
}
