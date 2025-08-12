import java.util.Scanner;
public class reajustesalario {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in);
      
      
      System.out.print("Qual o seu Salario?");
       double salario = en.nextDouble();
       double novo_salario = 0;
       double taxa = 0;
       double valor_aumento = 0;
       
        if (salario<=280.00) {
        	taxa = 0.20;
        	novo_salario = (salario+(salario*taxa));
        	valor_aumento = (salario*taxa);
        } else if(salario >280.00 && salario <= 700.00) {
    	    taxa = 0.15;
    	    novo_salario = (salario+(salario*taxa));
    	    valor_aumento = (salario*taxa);
        } else if (salario > 700.00 && salario < 1500.00) {
    	    taxa = 0.10;
    	    novo_salario = (salario+(salario*taxa));
    	    valor_aumento = (salario*taxa);
        } else {
    	    taxa = 0.05;
    	    novo_salario = (salario+(salario*taxa));
    	    valor_aumento = (salario*taxa);
       }
       System.out.print("Salario informado: "+salario+"\nPercentual de aumento aplicado: "+(taxa*100)+"% \n O valor do aumento: "+valor_aumento+"\nO Salario com aumento aplicado: "+novo_salario); 
      
      en.close();
  }
}
