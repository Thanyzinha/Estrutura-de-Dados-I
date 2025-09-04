import java.util.Scanner;

public class Tarefa394 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[50];
        double[] n1 = new double[50];
        double[] n2 = new double[50];
        double[] media = new double[50];

        for (int i=0; i<50; i++) {
            System.out.print("Nome do aluno " + (i+1) + ": ");
            nomes[i] = sc.nextLine();
            System.out.print("Nota 1: ");
            n1[i] = sc.nextDouble();
            System.out.print("Nota 2: ");
            n2[i] = sc.nextDouble();
            sc.nextLine();
            media[i] = (n1[i]*3 + n2[i]*7)/10;
        }

        System.out.println("\nAlunos:");
        for (int i=0; i<50; i++)
            System.out.println(nomes[i] + " - " + n1[i] + ", " + n2[i] + " - Média: " + media[i]);

        sc.close();
    }
}
