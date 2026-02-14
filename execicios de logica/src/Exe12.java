import java.util.Scanner;

public class Exe12 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("fala um numeros com tres casa decimal: ");
        int n = sc.nextInt();

  
        int nu = n / 10000;
        int na = (n / 1000) % 10;
        int no = (n / 100) % 10;
        int ni = (n / 10) % 10;
        int ne = n % 10;


        System.out.printf("primeiro numero %d sengudo %d treceiro %d uantro %d quinto %d", nu, na, no, ni, ne);
        


    }
}

        