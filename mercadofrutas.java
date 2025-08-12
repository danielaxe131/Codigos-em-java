import java.util.Scanner;

public class mercadofrutas {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Quantidade de morangos (Kg): ");
        double morangos = en.nextDouble();
        System.out.print("Quantidade de maçãs (Kg): ");
        double macas = en.nextDouble();

        double precoMorango;
         if (morangos <= 5) {
           precoMorango = 2.50;
        } else {
           precoMorango = 2.20;
        }
        double precoMaca;
         if (macas <= 5) {
            precoMaca = 1.80;
        } else {
            precoMaca = 1.50;
        }
        double totalMorango = morangos * precoMorango;
        double totalMaca = macas * precoMaca;
        double totalKg = morangos + macas;
        double totalCompra = totalMorango + totalMaca;

        if (totalKg > 8 || totalCompra > 25) {
            totalCompra = totalCompra * 0.9; 
        }

        System.out.print("Total a pagar: R$ " + totalCompra + "\n");

        en.close();
    }
}
