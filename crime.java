import java.util.Scanner;

public class crime {
	 public static void main(String[] args) {
	        Scanner en = new Scanner(System.in);

	        String[] perguntas = {"Telefonou para a vítima? (s/n)","Esteve no local do crime? (s/n)",
	        "Mora perto da vítima? (s/n)", "Devia para a vítima? (s/n)","Já trabalhou com a vítima? (s/n)"
	        };

	        int sim = 0;

	        for (String pergunta : perguntas) {
	            System.out.print(pergunta + " ");
	            String resposta = en.next().toLowerCase();
	             if (resposta.equals("s")) {
	                sim++;
	            }
	        }

	        System.out.println("\nClassificaçao:");

	        if (sim == 2) {
	            System.out.println("Suspeita");
	        } else if (sim >= 3 && sim <= 4) {
	            System.out.println("Cumplice");
	        } else if (sim == 5) {
	            System.out.println("Assassino");
	        } else {
	            System.out.println("Inocente");
	        }

	        en.close();
	    }
	}
