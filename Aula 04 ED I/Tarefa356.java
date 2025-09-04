import java.util.Scanner;

public class Tarefa356 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[15];
        double[] pr1 = new double[15];
        double[] pr2 = new double[15];
        double[] media = new double[15];
        String[] situacao = new String[15];

        for (int i=0; i<15; i++) {
            System.out.print("Nome do aluno " + (i+1) + ": ");
            nomes[i] = sc.nextLine();
            System.out.print("PR1: ");
            pr1[i] = sc.nextDouble();
            System.out.print("PR2: ");
            pr2[i] = sc.nextDouble();
            sc.nextLine();

            media[i] = Math.round((pr1[i]+pr2[i])/2);
            situacao[i] = (media[i]>=60) ? "AP" : "RP";
        }

        System.out.println("\nAlunos:");
        for (int i=0; i<15; i++) {
            System.out.println(nomes[i] + " - " + pr1[i] + ", " + pr2[i] + " - Média: " + media[i] + " - " + situacao[i]);
        }

        sc.close();
    }
}
