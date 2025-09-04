import java.util.Scanner;

public class Tarefa358 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] compra = new double[100];
        double[] venda = new double[100];
        int lucro = 0;

        for (int i = 0; i < 100; i++) {
            System.out.print("Preço de compra da mercadoria " + (i+1) + ": ");
            compra[i] = sc.nextDouble();
            System.out.print("Preço de venda da mercadoria " + (i+1) + ": ");
            venda[i] = sc.nextDouble();
            if (venda[i] > compra[i]) lucro++;
        }

        System.out.println("Quantidade de mercadorias que geram lucro: " + lucro);
        sc.close();
    }
}
