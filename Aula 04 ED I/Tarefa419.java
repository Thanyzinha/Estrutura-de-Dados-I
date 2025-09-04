import java.util.Scanner;

public class Tarefa419 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] A = new int[5][5];
        int[][] B = new int[5][5];
        int[][] diff = new int[5][5];

        System.out.println("Matriz A:");
        for (int i=0;i<5;i++)
            for (int j=0;j<5;j++)
                A[i][j]=sc.nextInt();

        System.out.println("Matriz B:");
        for (int i=0;i<5;i++)
            for (int j=0;j<5;j++)
                B[i][j]=sc.nextInt();

        for (int i=0;i<5;i++)
            for (int j=0;j<5;j++)
                diff[i][j]=A[i][j]-B[i][j];

        System.out.println("Matriz diferença A-B:");
        for (int i=0;i<5;i++){
            for (int j=0;j<5;j++) System.out.print(diff[i][j]+"\t");
            System.out.println();
        }

        sc.close();
    }
}
