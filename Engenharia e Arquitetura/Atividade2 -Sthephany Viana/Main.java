public class Main {

    public static void main(String[] args) {

        // Instanciando Pessoa
        Pessoa pessoa = new Pessoa("Maria Silva");
        System.out.println(pessoa);

        // Instanciando Pessoa Fisica
        PessoaFisica pessoaFisica = new PessoaFisica("João Santos", 12345678901L);
        System.out.println(pessoaFisica);

        // Instanciando Pessoa Juridica
        PessoaJuridica pessoaJuridica = new PessoaJuridica("Tech Solutions Ltda", 12345678000199L);
        System.out.println(pessoaJuridica);

        // Instanciando Funcionario
        Funcionario funcionario = new Funcionario("Carlos Oliveira", 98765432100L, 1001);
        System.out.println(funcionario);
    }
}
