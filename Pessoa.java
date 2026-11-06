import java.time.LocalDate;

public class Pessoa {

    private String nome;
    private String cpf;
    private String telefone;
    private LocalDate nascimento;
    private String senha;

    public Pessoa(String nome, String cpf, String telefone,
                  LocalDate nascimento, String senha) {

        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.nascimento = nascimento;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public String getSenha() {
        return senha;
    }

    public void apresentar() {
        System.out.println("Nome: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Telefone: " + telefone);
        System.out.println("Nascimento: " + nascimento);
        System.out.println("Senha: " + senha);
    }
}