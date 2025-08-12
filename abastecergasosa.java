import java.util.Scanner;

public class abstecergasosa {
	public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o tipo de combustível (A-alcool, G-gasolina): ");
        String tipo = en.next().toUpperCase();
         if (tipo.equals("A")|| tipo.equals("G")) {
        System.out.print("Digite a quantidade de litros vendidos: ");
        double litros = en.nextDouble();

        double precoLitro = 0;
        double desconto = 0;

        if (tipo.equals("A")) {
            precoLitro = 1.90;
             if (litros <= 20) {
                desconto = 0.03;
            } else {
                desconto = 0.05;
            }
        } else {
            precoLitro = 2.50;
             if (litros <= 20) {
                desconto = 0.04;
            } else {
                desconto = 0.06;
            }
        }
          
        double valorTotal = litros * precoLitro;
        double valorDesconto = valorTotal * desconto;
        double valorFinal = valorTotal - valorDesconto;

        System.out.printf("Valor total: R$\n"+ valorTotal);
        System.out.printf("Desconto: R$ n"+ valorDesconto);
        System.out.printf("Valor a pagar: R$\n"+ valorFinal);
      }else {
    	  System.out.printf("tipo invalido!"); 
       }
        
        
        en.close();
    }
}
