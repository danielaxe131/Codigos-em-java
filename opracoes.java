import java.util.Scanner;

public class operacoes {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double num1 = en.nextDouble();

        System.out.print("Digite o segundo número: ");
        double num2 = en.nextDouble();

        System.out.println("Escolha a operação: \n1 - Soma\n 2 - Subtraçao\n3 - Multiplicaçao\n4 - Divisão");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Digite a opção (1/2/3/4): ");
        int opcao = en.nextInt();

        double resultado = 0;
        boolean operacaoValida = true;

        switch (opcao) {
            case 1:
                resultado = num1 + num2;
                break;
            case 2:
                resultado = num1 - num2;
                break;
            case 3:
                resultado = num1 * num2;
                break;
            case 4:
                resultado = num1 / num2;
                break;
        }

        if (operacaoValida) {
            System.out.println("\nResultado: " + resultado);

            if (resultado % 2 == 0) {
               System.out.println("O resultado é par.");
            } else {
               System.out.println("O resultado é ímpar.");
            }

            if (resultado > 0) {
               System.out.println("O resultado é positivo.");
            } else if (resultado < 0) {
               System.out.println("O resultado é negativo.");
            } else {
               System.out.println("O resultado é zero.");
            }

            int parteInteira = (int) resultado;
             if (resultado == parteInteira) {
               System.out.println("O resultado é inteiro.");
            } else {
               System.out.println("O resultado é decimal.");
            }
        }

        en.close();
    }
}
