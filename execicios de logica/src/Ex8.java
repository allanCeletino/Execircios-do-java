import java.util.Scanner;

public class Ex8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos colegas trabalham com você: ");
        int quantidade = sc.nextInt();

        int[] notas = new int[quantidade];

        for (int i = 0; i < quantidade; i++) {
    System.out.print("Fale a nota do colega " + (i + 1) + " (1 a 10): ");
    
    int nota = sc.nextInt();

      if (nota >= 1 && nota <= 10) {
        notas[i] = nota;
       } else {
        System.out.println("Erro: nota inválida. Digite entre 1 e 10.");
        i--; // força repetir para o mesmo colega
        }
    }

        

        for (int i = 0; i < quantidade; i++) {
            System.out.println("Colega " + (i + 1) + ": " + notas[i]);
        }

        sc.close();
    
    }
}

