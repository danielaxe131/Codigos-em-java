import java.util.Scanner;

public class selecionadordegeneros {
  public static void main(String[] args) {
	  Scanner en = new Scanner(System.in);
	  
	  System.out.print("Digite: M- masculino F- feminino:");
	  String sexo = en.next();
	  
	  switch(sexo.toUpperCase()) {
	  case("M"):
	   System.out.print("você selecionou Masculino");
	   break;
	  case("F") :
	   System.out.print("você selecionou Feminino");
	   break;
	 }
	  en.close();

  } 
}
