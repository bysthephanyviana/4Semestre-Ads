public class PessoaFisica extends Pessoa {

    private long cpf;

    // Construtor padrão (vazio)
    public PessoaFisica() {
    }

    // Construtor com todos os parâmetros (nome herdado + cpf)
    public PessoaFisica(String nome, long cpf) {
        super(nome);
        this.cpf = cpf;
    }

    public long getCpf() {
        return cpf;
    }

    public void setCpf(long cpf) {
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return "Pessoa Fisica{" +
                "nome='" + getNome() + '\'' +
                ", cpf=" + cpf +
                '}';
    }
}
