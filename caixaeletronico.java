import java.util.Scanner;

public class caixaeletronico {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o valor do saque: min - R$ 10.00 max - R$ 600.00\n:");
         int valor_saque = en.nextInt();

       if (valor_saque >= 10 && valor_saque <= 600) {
        	
         int restante = valor_saque;
         int notas100 = restante / 100;
         restante = restante % 100;
         int notas50 = restante / 50;
         restante = restante % 50;
         int notas10 = restante / 10;
         restante = restante % 10;
         int notas5 = restante / 5;
         restante = restante % 5;

            int notas1 = restante;
          System.out.println("Para sacar R$" + valor_saque + ", sacandom com as seguintes notas");
            if (notas100 > 0) System.out.println(notas100 + " nota(s) de R$ 100");
            if (notas50 > 0) System.out.println(notas50 + " nota(s) de R$ 50");
            if (notas10 > 0) System.out.println(notas10 + " nota(s) de R$ 10");
            if (notas5 > 0) System.out.println(notas5 + " nota(s) de R$ 5");
            if (notas1 > 0) System.out.println(notas1 + " nota(s) de R$ 1");

        } else {
           System.out.println("Valor digitado fora dos limites: min - R$ 10.00 max - R$ 600.00");
        }

        en.close();
    }
}
