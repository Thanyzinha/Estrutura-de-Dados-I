import java.util.Scanner;

public class Tarefa370 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Número de voos: ");
        int nVoos = sc.nextInt();
        int[] lugares = new int[nVoos];

        for (int i=0; i<nVoos; i++) {
            System.out.print("Lugares disponíveis voo " + (i+1) + ": ");
            lugares[i] = sc.nextInt();
        }

        while (true) {
            System.out.print("ID do cliente (0 para sair): ");
            int id = sc.nextInt();
            if (id == 0) break;

            System.out.print("Número do voo: ");
            int voo = sc.nextInt();
            if (voo<1 || voo>nVoos) System.out.println("Voo inválido");
            else if (lugares[voo-1]>0) {
                System.out.println("Reserva confirmada! Cliente: " + id + " Voo: " + voo);
                lugares[voo-1]--;
            } else System.out.println("Sem lugares disponíveis");
        }

        sc.close();
    }
}
