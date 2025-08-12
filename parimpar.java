import java.util.Scanner;

public class parimpar {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite um numero inteiro");
         int num = en.nextInt();
        if (num%2==0) {
        	System.out.print("o numero "+num+"é par");	
        }else {
        	System.out.print("o numero "+num+"é impar");
        }

        en.close();
    }
}
