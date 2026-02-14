import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
      
     Scanner sc = new Scanner(System.in);
     System.out.println("1-conta em 5 em 5 ate 100\n2-escolha um numero é vou conta de praze para frente");

     int escolha = sc.nextInt();

     switch(escolha){
      case 1:
        int i = 0;
        while (i < 21) {
        System.out.println("Número: " + (i * 5));
        i++; }
        break;


        case 2:
        System.out.print("Digite um número inteiro: ");
        long  numero = sc.nextInt();
        while(numero !=  0){
          System.out.println("Número: " + numero);
          numero--; }
        break;


        default:
        System.out.println("Opção inválida.");
        break;
     
          }
        sc.close();
    }   
}
