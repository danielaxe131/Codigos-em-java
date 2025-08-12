import java.util.Scanner;
public class ladostriangulo{
   public static void main(String[]args){
      Scanner en  =  new Scanner(System.in); 
      
      double[] lado = new double [3];
      
       for(int n = 0; n<lado.length;n++) {
      	System.out.print("Digite o valor do º"+(n+1)+" lado: ");
      	 lado[n] = en.nextDouble();
       }
     if ((lado[0]+lado[1])<lado[2] || (lado[1]+lado[2])<lado[0] || (lado[2]+lado[0])<lado[1] ) {
    	 System.out.print("Não é um triangulo");  
     }else{
           if (lado[0]==lado[1] && lado[0]==lado[2]) {
    	    System.out.print("Triangulo equilatero"); 
    	   }else if (lado[0] == lado[1] || lado[1] == lado[2] || lado[0] == lado[2]) {
    	    System.out.print("Triangulo isósceles"); 
    	   }else {
    	    System.out.print("Triangulo escaleno");
        }   
     }	 
      en.close();
  }
}
