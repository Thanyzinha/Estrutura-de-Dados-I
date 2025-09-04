import java.util.Scanner;

public class Tarefa360 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int data;

        do {
            System.out.print("Digite a data de nascimento (ddmm) ou 9999 para sair: ");
            data = sc.nextInt();
            if (data == 9999) break;

            int dia = data / 100;
            int mes = data % 100;
            String signo = "";

            if (mes == 1) signo = (dia <= 20) ? "Capricórnio" : "Aquário";
            else if (mes == 2) signo = (dia <= 19) ? "Aquário" : "Peixes";
            else if (mes == 3) signo = (dia <= 20) ? "Peixes" : "Áries";
            else if (mes == 4) signo = (dia <= 20) ? "Áries" : "Touro";
            else if (mes == 5) signo = (dia <= 20) ? "Touro" : "Gêmeos";
            else if (mes == 6) signo = (dia <= 20) ? "Gêmeos" : "Câncer";
            else if (mes == 7) signo = (dia <= 21) ? "Câncer" : "Leão";
            else if (mes == 8) signo = (dia <= 22) ? "Leão" : "Virgem";
            else if (mes == 9) signo = (dia <= 22) ? "Virgem" : "Libra";
            else if (mes == 10) signo = (dia <= 22) ? "Libra" : "Escorpião";
            else if (mes == 11) signo = (dia <= 21) ? "Escorpião" : "Sagitário";
            else if (mes == 12) signo = (dia <= 21) ? "Sagitário" : "Capricórnio";

            System.out.println("Signo: " + signo);

        } while (data != 9999);

        sc.close();
    }
}
