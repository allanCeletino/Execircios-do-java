import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos alunos? ");
        int quantidadeAlunos = sc.nextInt();
        sc.nextLine();

        String[] alunos = new String[quantidadeAlunos];
        double[] notas = new double[quantidadeAlunos];

        // Entrada de dados
        for (int i = 0; i < quantidadeAlunos; i++) {

            System.out.print("Nome do aluno " + (i + 1) + ": ");
            alunos[i] = sc.nextLine();

            double nota;
            while (true) {
                System.out.print("Nota de " + alunos[i] + " (0 a 10): ");
                nota = sc.nextDouble();

                if (nota >= 0 && nota <= 10) {
                    break;
                }

                System.out.println("Erro: nota inválida.");
            }

            notas[i] = nota;
            sc.nextLine(); // limpa buffer
        }

        // Saída
        System.out.println("\nAlunos e suas notas:");
        for (int i = 0; i < quantidadeAlunos; i++) {
            System.out.println(alunos[i] + " - Nota: " + notas[i]);
        }

        
        
        System.out.println("1 - Média da turma\n2 - Alunos aprovados\n3 - Alunos reprovados\n4 - Desvio padrão\n5 - Alunos acima da média\n6 - Alunos abaixo da média");
        int opcao = sc.nextInt();
        switch (opcao) {
            case 1: 
            
            System.out.print("á media da turma e a soma da nota de " + alunos[quantidadeAlunos] );
                

                
                break;
        
            default:
                break;
        }
        System.out.println("\nAlunos aprovados:");
        for(int i = 0; i < quantidadeAlunos; i++) {
            if (notas[i] >= 6) {
                System.out.println(alunos[i] + " - Nota: " + notas[i]);
            }
        }

      sc.close();
    }
}
