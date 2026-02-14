import java.util.Scanner;

public class Ex5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); 

        mostrarMenu();
        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                tabuada(sc);
                break;

            case 2:
                fatorial(sc);
                break;

            case 3:
                fibonacci(sc);
                break;

            case 4:
                derivadas(sc);
                break;

            case 5:
                integral(sc);
                break;

            case 6:
                areaCirculo(sc);
                break;

            case 7:
                volumeCilindro(sc);
                break;

            case 8:
                equacaoSegundoGrau(sc);
                break;

            default:
                System.out.println("Opção inválida.");
        }

        sc.close();
    }

    // ===== MENU =====
    private static void mostrarMenu() {
        System.out.println("===== MENU =====");
        System.out.println("1 - Tabuada");
        System.out.println("2 - Fatorial");
        System.out.println("3 - Fibonacci");
        System.out.println("4 - Derivada");
        System.out.println("5 - Integral");
        System.out.println("6 - area do circulo");
        System.out.println("7 - Volume do cilindro");
        System.out.println("8 - Equacao de segundo grau");
        System.out.print("Escolha uma opcao: ");
        System.err.println("");
    }

    // ===== TABUADA =====
    private static void tabuada(Scanner sc) {
        System.out.print("Escolha um numero: ");
        int numero = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }
    }

    // ===== FATORIAL =====
    private static void fatorial(Scanner sc) {
        System.out.print("Escolha um número: ");
        int numero = sc.nextInt();

        int resultado = numero;
        for (int i = numero - 1; i > 0; i--) {
            resultado *= i;
        }

        System.out.println("Fatorial: " + resultado);
    }

    // ===== FIBONACCI =====
    private static void fibonacci(Scanner sc) {
        System.out.print("Quantidade de termos: ");
        int termos = sc.nextInt();

        long atual = 0;
        long proximo = 1;

        System.out.print("Sequência: ");
        for (int i = 0; i < termos; i++) {
            System.out.print(atual + " ");
            long soma = atual + proximo;
            atual = proximo;
            proximo = soma;
        }
        System.out.println();
    }

    // ===== DERIVADAS =====
    private static void derivadas(Scanner sc) {
        System.out.println("1 - Regra da potência");
        System.out.println("2 - Regra do produto");
        System.out.println("3 - Regra do quociente");
        System.out.println("4 - Derivação até zero");
        System.out.print("Escolha: ");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                System.out.print("Coeficiente (a): ");
                int coeficiente = sc.nextInt();

                System.out.print("Expoente (n): ");
                int expoente = sc.nextInt();

                int novoCoeficiente = coeficiente * expoente;
                int novoExpoente = expoente - 1;

                System.out.println("Derivada:");
                System.out.println(novoCoeficiente + "x^" + novoExpoente);
                break;

            case 2:
                System.out.println("Derivada de dois termos (a·x^n + b·x^m)");

                System.out.print("Primeiro termo - Coeficiente (a): ");
                int coeficiente1 = sc.nextInt();

                System.out.print("Expoente (n): ");
                int expoente1 = sc.nextInt();

                System.out.print("Segundo termo - Coeficiente (b): ");
                int coeficiente2 = sc.nextInt();

                System.out.print("Expoente (m): ");
                int expoente2 = sc.nextInt();

                int novoCoef1 = coeficiente1 * expoente1;
                int novoExpo1 = expoente1 - 1;

                int novoCoef2 = coeficiente2 * expoente2;
                int novoExpo2 = expoente2 - 1;

                System.out.println("Derivada:");
                System.out.println(
                    novoCoef1 + "x^" + novoExpo1 + " + " +
                    novoCoef2 + "x^" + novoExpo2
                );
                break;

            case 3:
                System.out.println("Derivada de quociente (a·x^n / b·x^m)");

                System.out.print("Primeiro termo - Coeficiente (a): ");
                int coeficiente1q = sc.nextInt();

                System.out.print("Expoente (n): ");
                int expoente1q = sc.nextInt();

                System.out.print("Segundo termo - Coeficiente (b): ");
                int coeficiente2q = sc.nextInt();

                System.out.print("Expoente (m): ");
                int expoente2q = sc.nextInt();

                int novoCoef1q = coeficiente1q * expoente1q;
                int novoExpo1q = expoente1q - 1;

                int novoCoef2q = coeficiente2q * expoente2q;
                int novoExpo2q = expoente2q - 1;

                int denominador = coeficiente2q * coeficiente2q;
                System.out.println("Derivada:");
                System.out.println(
                    "(" + novoCoef1q + "x^" + novoExpo1q + " - " + novoCoef2q + "x^" + novoExpo2q + ") / " + denominador
                );
                break;

            case 4:
                System.out.print("Escolha um número: ");
                int numero = sc.nextInt();
                
                System.out.print("Escolha o expoente: ");
                int exp = sc.nextInt();
                
                int resultado = numero;
                for (int i = 1; i < exp; i++) {
                    resultado *= numero;
                }
                
                System.out.println("Resultado: " + resultado);
                break;

            default:
                System.out.println("Opção inválida.");
                break;
        }
    }

    // ===== INTEGRAL =====
    private static void integral(Scanner sc) {
        System.out.print("Coeficiente (a): ");
        int coeficiente = sc.nextInt();

        System.out.print("Expoente (n): ");
        int expoente = sc.nextInt();

        int novoCoeficiente = coeficiente / (expoente + 1);
        int novoExpoente = expoente + 1;

        System.out.println("Integral:");
        System.out.println(novoCoeficiente + "x^" + novoExpoente + " + C");
    }

    // ===== ÁREA DO CÍRCULO =====
    private static void areaCirculo(Scanner sc) {
        System.out.print("Raio do círculo: ");
        double raio = sc.nextDouble();

        double area = Math.PI * raio * raio;

        System.out.printf("Área do círculo: %.2f%n", area);
    }

    // ===== VOLUME DO CILINDRO =====
    private static void volumeCilindro(Scanner sc) {
        System.out.print("Raio da base: ");
        double raio = sc.nextDouble();

        System.out.print("Altura: ");
        double altura = sc.nextDouble();

        double volume = Math.PI * raio * raio * altura;

        System.out.printf("Volume do cilindro: %.2f%n", volume);
    }

    // ===== EQUAÇÃO DE SEGUNDO GRAU =====
    private static void equacaoSegundoGrau(Scanner sc) {
        System.out.print("Coeficiente a: ");
        double a = sc.nextDouble();

        System.out.print("Coeficiente b: ");
        double b = sc.nextDouble();

        System.out.print("Coeficiente c: ");
        double c = sc.nextDouble();

        double discriminante = (b * b) - (4 * a * c);

        if (discriminante < 0) {
            System.out.println("A equação não possui raízes reais.");
        } else if (discriminante == 0) {
            double raiz = -b / (2 * a);
            System.out.printf("Raiz única: %.2f%n", raiz);
        } else {
            double raiz1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            double raiz2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            System.out.printf("Primeira raiz: %.2f%n", raiz1);
            System.out.printf("Segunda raiz: %.2f%n", raiz2);
        }
    }
}