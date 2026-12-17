public class FuncionarioBuilder {

    private String nome;
    private int idade;

    public static FuncionarioBuilder create() {
        return new FuncionarioBuilder();
    }

    public FuncionarioBuilder nome(String nome) {
        this.nome = nome;
        return this;
    }

    public FuncionarioBuilder idade(int idade) {
        this.idade = idade;
        return this;
    }

    public Funcionario build() {
        return new Funcionario(nome, idade);
    }

}
