import java.util.Scanner;

public class inteirooudecimal {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        double num = en.nextDouble();

        int parteInteira = (int) num;  

        if (num == parteInteira) {
            System.out.println("O número é inteiro.");
        } else {
            System.out.println("O número é decimal.");
        }


        en.close();
    }
}
