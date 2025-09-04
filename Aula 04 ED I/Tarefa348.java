import java.util.Scanner;

public class Tarefa348 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[5];
        double[] nota1 = new double[5];
        double[] nota2 = new double[5];
        double[] media = new double[5];

        for (int i=0; i<5; i++) {
            System.out.print("Nome do aluno " + (i+1) + ": ");
            nomes[i] = sc.nextLine();
            System.out.print("Nota 1: ");
            nota1[i] = sc.nextDouble();
            System.out.print("Nota 2: ");
            nota2[i] = sc.nextDouble();
            sc.nextLine();
            media[i] = (nota1[i] + nota2[i]) / 2;
        }

        System.out.println("\nAlunos e médias:");
        for (int i=0; i<5; i++) {
            System.out.println(nomes[i] + " - " + nota1[i] + ", " + nota2[i] + " - Média: " + media[i]);
        }

        sc.close();
    }
}
