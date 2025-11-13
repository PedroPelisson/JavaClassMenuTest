import java.util.Scanner;

public class test {
    public static void main (String[] args) {

        menu();

    }

    public static void menu() {
        System.out.println("Selecione uma opção:");
        System.out.println("1) Continuar");
        System.out.println("2) Sair");
        System.out.println("Responda com o numero da opção.");

        Scanner scanner = new Scanner(System.in);
        int opcao = scanner.nextInt();

        while (opcao != 1 && opcao != 2) {
            System.out.println("Valor inválido. Tente novamente.");
            opcao = scanner.nextInt();
        }

        if (opcao == 2) {
            System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
        } else {
            operacao();
        }

        System.out.println("");
    }

    public static void operacao() {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma palavra: ");
        String palavra = scanner.next();

        System.out.println("A sua palavra é: " + palavra);

        System.out.println("");

        menu();

    }

}
