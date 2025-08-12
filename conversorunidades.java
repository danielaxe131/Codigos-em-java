import java.util.Scanner;
public class conversorunidades{
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
       
      System.out.print("digite um numero inteiro:");
      int  num = en.nextInt(); 
      int dezenas=0;
      int centenas=0;
      int unidade=0;
      centenas=(num/100);
      dezenas=((num%100)/10);
      unidade=(num%10);
      System.out.print("\nnumero: "+num+"\ncentenas: "+centenas+"\ndezenas: "
      +dezenas+"\nunidades: "+unidade);
       
     
      en.close();
  }
}
