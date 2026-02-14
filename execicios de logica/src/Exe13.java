import java.util.Scanner;

public class Exe13 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
          
        int resultado = 1;

        System.out.print("fala um numeros:  ");      
        int n = sc.nextInt();

      
        System.out.print("fale a sua " + n +  " portecias:  ");      
        int p = sc.nextInt();

        for(int i = 0; i <= p ; i++){
             resultado = resultado * n;
             System.out.println(resultado);
        }

       

    }
}

        