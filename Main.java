import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        var scanner = new Scanner(System.in);

        var fila = new ArrayList<String>();

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("1 - Entrar");
            System.out.println("2 - Próximo");
            System.out.println("3 - Atender");
            System.out.println("4 - Fim");

            opcao = scanner.nextInt();

            scanner.nextLine();

            if (opcao == 1) {

                System.out.print("Digite o nome: ");

                var nome = scanner.nextLine();

                fila.add(nome);

                System.out.println(nome + " entrou na fila.");

            } else if (opcao == 2) {

                if (fila.size() == 0) {

                    System.out.println("Fila vazia");

                } else {

                    System.out.println("Próximo: " + fila.get(0));
                }

            } else if (opcao == 3) {

                if (fila.size() == 0) {

                    System.out.println("Fila vazia");

                } else {

                    System.out.println(fila.get(0) + " foi atendido.");

                    fila.remove(0);
                }

            } else if (opcao == 4) {

                System.out.println("Programa encerrado.");

            } else {

                System.out.println("Opção inválida");
            }
        }

        scanner.close();
    }
}