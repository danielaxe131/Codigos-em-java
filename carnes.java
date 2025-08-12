import java.util.Scanner;

public class carnes {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Tipo de carne (F - Filé Duplo, A - Alcatra, P - Picanha): ");
        String tipo = en.next().toUpperCase();

        System.out.print("Quantidade (Kg): ");
        double quantidade = en.nextDouble();

        System.out.print("Pagamento no cartão Tabajara? (s/n): ");
        String cartao = en.next().toLowerCase();

        double precoPorKg = 0;
        String nomeCarne = "";

        switch (tipo) {
            case "F":
                nomeCarne = "Filé Duplo";
                precoPorKg = (quantidade <= 5) ? 4.90 : 5.80;
                break;
            case "A":
                nomeCarne = "Alcatra";
                precoPorKg = (quantidade <= 5) ? 5.90 : 6.80;
                break;
            case "P":
                nomeCarne = "Picanha";
                precoPorKg = (quantidade <= 5) ? 6.90 : 7.80;
                break;
            default:
                System.out.println("Tipo de carne inválido!");
                en.close();
                return;
        }

        double precoTotal = precoPorKg * quantidade;
        double desconto = 0;
        if (cartao.equals("s")) {
            desconto = precoTotal * 0.05;
        }
        double valorPagar = precoTotal - desconto;

        System.out.println("\n--- Cupom Fiscal ---");
        System.out.println("Tipo da carne: " + nomeCarne);
        System.out.printf("Quantidade: \n"+ quantidade);
        System.out.printf("Preço total: R$ \n"+ precoTotal);
        System.out.println("Pagamento com cartão Tabajara: " + (cartao.equals("s") ? "Sim" : "Não"));
        System.out.printf("Desconto: R$ \n"+ desconto);
        System.out.printf("Valor a pagar: R$\n"+valorPagar);

        en.close();
    }
}
