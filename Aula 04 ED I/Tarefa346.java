import java.util.Scanner;

public class Tarefa346 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();
        int opcao;

        do {
            System.out.println("\nMENU");
            System.out.println("1 - Comprimento");
            System.out.println("2 - Dois primeiros e dois últimos caracteres");
            System.out.println("3 - Frase invertida");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {
                case 1:
                    System.out.println("Tamanho: " + frase.length());
                    break;
                case 2:
                    String inicio = frase.length() >= 2 ? frase.substring(0,2) : frase;
                    String fim = frase.length() >= 2 ? frase.substring(frase.length()-2) : frase;
                    System.out.println("Início: " + inicio + " | Fim: " + fim);
                    break;
                case 3:
                    for (int i = frase.length()-1; i>=0; i--) System.out.print(frase.charAt(i));
                    System.out.println();
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while(opcao != 4);

        sc.close();
    }
}
