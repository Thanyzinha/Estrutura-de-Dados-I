import java.util.Scanner;

public class Tarefa354 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[15];

        for (int i=0; i<15; i++) {
            System.out.print("Digite o número " + (i+1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("\nLista:");
        for (int i=0; i<15; i++) {
            String tipo = (numeros[i]%2==0) ? "Par" : "Ímpar";
            System.out.println((i+1) + ". " + numeros[i] + " - " + tipo);
        }

        sc.close();
    }
}
