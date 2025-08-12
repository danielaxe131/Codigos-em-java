import java.util.Scanner;
public class pesoideal {
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in);
      
      System.out.print("digite sua altura (Em metros): ");
    double altura = en.nextDouble();
      System.out.print("digite seu peso (Em KG): ");
    double peso = en.nextDouble();
      System.out.print("digite seu sexo\n -M Masculino\n -f Feminino \n:");
    String sexo = en.next();
    
       double peso_ideal = 0; 
       
     switch(sexo.toUpperCase()){
       case "M":
        sexo="Masculino";
        peso_ideal=((72.7*altura)-58);
       break;
       case "F":
        sexo ="Feminino";
        peso_ideal=((62.1*altura)-44.7);
       break;
      }
       System.out.print("Altura: "+altura+"\nPeso: "+peso+"\nSexo: "+sexo+" \nO peso ideal: "+peso_ideal+"\n");
     if (peso == peso_ideal) {
    	 System.out.print("Voce esta no peso ideal");
      }else if (peso < peso_ideal) {
    	 System.out.print("Voce esta abaixo do peso ideal");
      } else {
    	 System.out.print("Voce esta acima do peso ideal");
      }
     
 en.close();
  }
}
