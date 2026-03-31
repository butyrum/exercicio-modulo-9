import java.util.Scanner;

public class ExercicioModulos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== DESAFIO 1: TABUADA ===");
        System.out.print("Digite um número para ver a tabuada: ");
        int numTabuada = scanner.nextInt();

        int i = 1;
        while (i <= 10) {
            System.out.println(numTabuada + " x " + i + " = " + (numTabuada * i));
            i++;
        }

        System.out.println("\n---------------------------\n");

        System.out.println("=== DESAFIO 2: MENU DE OPÇÕES ===");
        int opcao;

        scanner.nextLine();

        do {
            System.out.println("\nSelecione uma opção:");
            System.out.println("1: Continuar");
            System.out.println("2: Sair");
            System.out.print("Sua escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Digite uma palavra ou frase: ");
                String frase = scanner.nextLine();
                System.out.println("Você digitou: " + frase);
            } else if (opcao == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }

        } while (opcao != 2);

        scanner.close();
    }
}