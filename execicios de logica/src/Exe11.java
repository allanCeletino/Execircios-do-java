import java.util.Scanner;

public class Exe11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("fale a  horas, minutos, segundo: ");
        int hora = sc.nextInt();


        int horas = hora / 10000;
        int minutos = (hora / 100) % 100;
        int segundos = hora % 100;
       System.out.printf("horas são %d H %d M %d S", horas, minutos, segundos);

    }
}

        