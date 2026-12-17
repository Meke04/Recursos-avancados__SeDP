import java.util.List;

public class EmpresaBuilder {

    private String nome;
    private String endereco;
    private String numeroDeTelefone;
    List<Funcionario> funcionarios;

    public static EmpresaBuilder create() {
        return new EmpresaBuilder();
    }

    public EmpresaBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public EmpresaBuilder endereco(String endereco) {
        this.endereco = endereco;
        return this;
    }

    public EmpresaBuilder numeroDeTelefone(String numeroDeTelefone) {
        this.numeroDeTelefone = numeroDeTelefone;
        return this;
    }

    public EmpresaBuilder funcionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
        return this;
    }

    public Empresa build() {
        return new Empresa(nome, endereco, numeroDeTelefone, funcionarios);
    }
}
