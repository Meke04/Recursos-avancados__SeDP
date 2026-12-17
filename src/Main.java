//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(String[] args) {
    aplicacaoBuilder();
    System.out.println();
    aplicacaoStrategy();
    System.out.println();
    aplicacaoFactory();
}

public static void aplicacaoBuilder() {

    Empresa empresa = EmpresaBuilder.create().nome("Vale")
            .endereco("MG")
            .numeroDeTelefone("99-99999-9999")
            .funcionarios(List.of(FuncionarioBuilder.create().nome("Carlos").idade(40).build(),
                    FuncionarioBuilder.create().nome("Maria").idade(50).build())).build();


    System.out.println(empresa);
}

public static void aplicacaoStrategy() {

    BigDecimal recompensa = new BigDecimal("10000.00");

    System.out.println(RecompensaStrategy.parte(new Tank(), recompensa));
    System.out.println(RecompensaStrategy.parte(new Healer(), recompensa));
    System.out.println(RecompensaStrategy.parte(new DPS(), recompensa));

}

public static void aplicacaoFactory() {

    Classes jogador1 = ClassesFactory.getClasse(ClasseType.DPS2);

    jogador1.descricao();

    Classes jogador2 = ClassesFactory.getClasse(ClasseType.Tank2);

    jogador2.descricao();

    Classes jogador3 = ClassesFactory.getClasse(ClasseType.Healer2);

    jogador3.descricao();



}
