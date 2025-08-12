import java.util.Scanner;
public class preçoecodigo {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in);
      
      String[] dias= {"1-Domingo",  "2- Segunda","3- Terça", "4- Quarta", "5- Quinta", "6- Sexta", "7- Sabado"};
      
      System.out.print("Escolha o dia da semana, digite:\n 1-Domingo 2- Segunda 3- Terça 4- Quarta 5- Quinta 6- Sexta 7- Sabado\n:");
        int dia = en.nextInt();
        
        boolean valida=false;
        
        for (int n = 0 ; n< dias.length ; n++) {
        	if (dia-1 == n) {
        		System.out.print("\nDia Selecionado: "+dias[n]);
        	    valida = true;	
        	}
        }
        if (!valida) {
        	System.out.print("\nOpção invalida");
        }
      
      en.close();
  }
}
