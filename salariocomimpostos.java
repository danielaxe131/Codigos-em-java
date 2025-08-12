import java.util.Scanner;
public class salariocomimpostos {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in);
      
      
      System.out.print("Qual o valor da hora?");
        double Valor_hora = en.nextDouble();
       System.out.print("Quantas horas trabalhadas?"); 
        double Tempo_trabalhado = en.nextDouble();
        double salario = 0;
        double IR = 0;
        double salario_final= 0;
        
       salario = (Valor_hora*Tempo_trabalhado);
        if (salario <= 900.00) {
        	IR = 0;
        }else if( salario <= 1500.00) {
    	    IR = 0.05;
         } else if (salario <= 2500.00) {
    	    IR = 0.10;
    	   
         } else if (salario > 2500.00){
    	    IR = 0.20;   
       }
        salario_final= (salario-(salario*IR+salario*0.10+salario*0.03));
       
       System.out.print("Salário Bruto: ("+Valor_hora+"*"+Tempo_trabalhado+")  : "    		   
        +salario+"R$ \nSindicato(3%)   : "+salario*0.03+"\nIR("+(IR*100)+"%)     : "+(salario*IR));
       if (IR==0) {
    	 System.out.print(" - isento");  
       }
       System.out.print("\nINSS (10%)    : "+(salario*0.10)+"\nFGTS (11%)  : "
        +salario*0.11+"\nTotal de descontos: "
        +(salario*IR+salario*0.10)+"\nSalario liquido   : "
        +salario_final); 
      
      en.close();
  }
}
