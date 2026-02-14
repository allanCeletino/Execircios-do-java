import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) throws Exception {
        
      Scanner sc = new Scanner(System.in);
      

        System.out.print("Digite um número inteiro: ");
        int oneNumero = sc.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int twoNumero = sc.nextInt();
 

        System.out.print("Digite o terceiro número inteiro: ");
        int threeNumero = sc.nextInt();

        if( oneNumero > twoNumero && oneNumero > threeNumero) {
            System.out.println("O maior número é: " + oneNumero);
        } else if ( twoNumero > oneNumero && twoNumero > threeNumero) {
            System.out.println("O maior número é: " + twoNumero);
        } else {
            System.out.println("O maior número é: " + threeNumero);
        }
       sc.close(); 
    }   
}
