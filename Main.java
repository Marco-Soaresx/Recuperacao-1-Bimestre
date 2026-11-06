import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        FilaAtendimento fila = new FilaAtendimento();

        DateTimeFormatter formato =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int opcao;

        do {
            System.out.println("\n===== FILA DE ATENDIMENTO =====");
            System.out.println("1 - Cadastrar pessoa");
            System.out.println("2 - Chamar próxima pessoa");
            System.out.println("3 - Listar pessoas");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("CPF (somente números): ");
                    String cpf = entrada.nextLine();

                    System.out.print("Telefone: ");
                    String telefone = entrada.nextLine();

                    System.out.print("Nascimento (dd/MM/yyyy): ");
                    String data = entrada.nextLine();

                    try {
                        LocalDate nascimento =
                            LocalDate.parse(data, formato);

                        fila.cadastrarPessoa(nome, cpf, telefone, nascimento);

                    } catch (Exception e) {
                        System.out.println("Data inválida!");

                    }
                    break;

                case 2:
                    fila.chamarProxima();
                    break;

                case 3:
                    fila.listarPessoas();
                    break;

                case 0:
                    System.out.println("Sistema encerrado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        entrada.close();
    }
}