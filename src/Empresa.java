import java.util.List;

public class Empresa {
    private String nome;
    private String endereco;
    private String numeroDeTelefone;
    List<Funcionario> funcionarios;

    public Empresa(String nome, String endereco, String numeroDeTelefone, List<Funcionario> funcionarios) {
        this.nome = nome;
        this.endereco = endereco;
        this.numeroDeTelefone = numeroDeTelefone;
        this.funcionarios = funcionarios;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getNumeroDeTelefone() {
        return numeroDeTelefone;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }
}
