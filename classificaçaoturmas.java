import java.util.Scanner;
public class classificaçaoturmas {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      
      
      System.out.print("digite a primeira idade: ");
      int  idade_1 = en.nextInt(); 
      System.out.print("digite a segunda idade: ");
      int  idade_2 = en.nextInt();
      System.out.print("digite a terceira idade: ");
      int  idade_3 = en.nextInt();
      
      double media= ((idade_1+idade_2+idade_3)/3);
      
      if (media<25) {
      	  System.out.print("\nTurma jovem");  
      	 }else if (media>=25 && media <=40){
      	  System.out.print("\nTurma adulta");  
      	 }else if(media > 40) {
      	  System.out.print("\nTurma idosa");  
      	}

      en.close();
  }
}
