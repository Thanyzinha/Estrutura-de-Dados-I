import java.util.Scanner;

class Quarto {
    int leitos;
    double preco;
    String situacao = "livre";
    double despesas = 0;
    int diarias = 0;
}

public class Tarefa400 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Quarto[] quartos = new Quarto[50];
        for (int i=0; i<50; i++) quartos[i] = new Quarto();
        int opcao;

        do {
            System.out.println("\nHotel-Fazenda");
            System.out.println("1 - Cadastrar quartos");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Listar ocupados");
            System.out.println("4 - Alugar/reservar");
            System.out.println("5 - Entrar despesas");
            System.out.println("6 - Calcular despesa");
            System.out.println("7 - Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();

            switch(opcao) {
                case 1:
                    for (int i=0; i<50; i++) {
                        System.out.print("Leitos quarto " + (i+1) + ": ");
                        quartos[i].leitos = sc.nextInt();
                        System.out.print("Preço: ");
                        quartos[i].preco = sc.nextDouble();
                        quartos[i].situacao = "livre";
                    }
                    break;
                case 2:
                    for (int i=0; i<50; i++)
                        System.out.println("Quarto " + (i+1) + " - " + quartos[i].situacao);
                    break;
                case 3:
                    for (int i=0; i<50; i++)
                        if (!quartos[i].situacao.equals("livre"))
                            System.out.println("Quarto " + (i+1) + " - " + quartos[i].situacao);
                    break;
                case 4:
                    System.out.print("Quarto a alugar/reservar: ");
                    int q = sc.nextInt()-1;
                    if (quartos[q].situacao.equals("livre")) {
                        System.out.print("1-Alugar, 2-Reservar: ");
                        int t = sc.nextInt();
                        quartos[q].situacao = (t==1)?"alugado":"reservado";
                        System.out.print("Diárias: ");
                        quartos[q].diarias = sc.nextInt();
                    } else System.out.println("Quarto indisponível!");
                    break;
                case 5:
                    System.out.print("Quarto: ");
                    int q2 = sc.nextInt()-1;
                    System.out.print("Despesa extra: ");
                    quartos[q2].despesas += sc.nextDouble();
                    break;
                case 6:
                    System.out.print("Quarto: ");
                    int q3 = sc.nextInt()-1;
                    double total = quartos[q3].preco*quartos[q3].diarias + quartos[q3].despesas;
                    System.out.println("Despesa total: R$ " + total);
                    break;
            }
        } while(opcao != 7);

        sc.close();
    }
}
