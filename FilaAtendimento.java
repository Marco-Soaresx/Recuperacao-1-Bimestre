import java.time.LocalDate;
import java.util.ArrayList;

public class FilaAtendimento {

    private ArrayList<Pessoa> pessoas;
    private int numeroSenha;

    public FilaAtendimento() {
        pessoas = new ArrayList<>();
        numeroSenha = 1;
    }

    public void cadastrarPessoa(String nome, String cpf,
                                String telefone, LocalDate nascimento) {

        for (Pessoa p : pessoas) {

            if (p.getCpf().equals(cpf)) {
                System.out.println("CPF já cadastrado!");
                return;
            }
        }

        String senha = "A" + numeroSenha;
        numeroSenha++;

        Pessoa pessoa = new Pessoa(nome, cpf, telefone,
                                   nascimento, senha);

        pessoas.add(pessoa);

        System.out.println("Pessoa cadastrada!");
        System.out.println("Senha: " + senha);
    }

    public void chamarProxima() {

        if (pessoas.isEmpty()) {
            System.out.println("Fila vazia!");
            return;
        }

        int posicao = 0;

        for (int i = 1; i < pessoas.size(); i++) {

            if (pessoas.get(i).getNascimento()
                    .isBefore(pessoas.get(posicao).getNascimento())) {

                posicao = i;
            }
        }

        Pessoa chamada = pessoas.remove(posicao);

        System.out.println("\nPróxima pessoa:");
        chamada.apresentar();
    }

    public void listarPessoas() {

        if (pessoas.isEmpty()) {
            System.out.println("Fila vazia!");
        } else {

            for (Pessoa p : pessoas) {
                System.out.println("----------------");
                p.apresentar();
            }
        }
    }
}