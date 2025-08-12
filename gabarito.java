import java.util.Scanner;

public class gabarito {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        char[] gabarito = {'a', 'a', 'b', 'b', 'c', 'c', 'd', 'd', 'e', 'e'};
        char[] respostas = new char[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite a resposta da questão " + (i + 1) + ": ");
            respostas[i] = en.next().toLowerCase().charAt(0);
        }
        System.out.println("\nResultado:");
        for (int i = 0; i < 10; i++) {
            if (respostas[i] == gabarito[i]) {
                System.out.println("Q" + (i + 1) + " : " + respostas[i] + " : Correto");
            } else {
                System.out.println("Q" + (i + 1) + " : " + respostas[i] + " : Errada, resposta correta (" + gabarito[i] + ")");
            }
        }

        en.close();
    }
}
