import java.util.Scanner;
import java.util.ArrayList;

public class Tarefa398 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> codigos = new ArrayList<>();
        ArrayList<Integer> estoque = new ArrayList<>();
        ArrayList<Double> precos = new ArrayList<>();
        double totalVendido = 0;

        // Cadastro de produtos
        while (true) {
            System.out.print("Código do produto (-1 para sair): ");
            int cod = sc.nextInt();
            if (cod == -1) break;

            System.out.print("Quantidade em estoque: ");
            int qtd = sc.nextInt();
            System.out.print("Preço de venda: ");
            double preco = sc.nextDouble();

            codigos.add(cod);
            estoque.add(qtd);
            precos.add(preco);
        }

        // Vendas
        while (true) {
            System.out.print("Código do produto para venda (0 para sair): ");
            int codVenda = sc.nextInt();
            if (codVenda == 0) break;

            int idx = codigos.indexOf(codVenda);
            if (idx == -1) {
                System.out.println("Produto não cadastrado!");
                continue;
            }

            System.out.print("Quantidade desejada: ");
            int qtdReq = sc.nextInt();
            if (qtdReq <= estoque.get(idx)) {
                estoque.set(idx, estoque.get(idx) - qtdReq);
                totalVendido += qtdReq * precos.get(idx);
                System.out.println("Venda realizada!");
            } else {
                System.out.println("Estoque insuficiente!");
            }
        }

        // Listagem final
        System.out.println("\nTotal vendido: R$ " + totalVendido);
        System.out.println("Estoque restante:");
        for (int i=0; i<codigos.size(); i++)
            System.out.println("Código: " + codigos.get(i) + " - Estoque: " + estoque.get(i) + " - Preço: " + precos.get(i));

        sc.close();
    }
}
