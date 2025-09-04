import java.util.Scanner;

public class Tarefa413 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[5][5];

        System.out.println("Digite valores da matriz 5x5:");
        for (int i=0; i<5; i++)
            for (int j=0; j<5; j++)
                m[i][j] = sc.nextInt();

        System.out.println("Matriz:");
        for (int i=0; i<5; i++) {
            for (int j=0; j<5; j++) System.out.print(m[i][j] + "\t");
            System.out.println();
        }

        int somaQuad = 0;
        for (int i=1; i<5; i++)
            for (int j=0; j<i; j++)
                if (m[i][j]%2!=0) somaQuad += m[i][j]*m[i][j];

        System.out.println("Raiz quadrada da soma dos ímpares abaixo da diagonal: " + Math.sqrt(somaQuad));
        sc.close();
    }
}
