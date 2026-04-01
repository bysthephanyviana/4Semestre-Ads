public class Funcionario extends PessoaFisica {

    private int matricula;

    // Construtor padrão (vazio)
    public Funcionario() {
    }

    // Construtor com todos os parâmetros (nome e cpf herdados + matricula)
    public Funcionario(String nome, long cpf, int matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Funcionario{" +
                "nome='" + getNome() + '\'' +
                ", cpf=" + getCpf() +
                ", matricula=" + matricula +
                '}';
    }
}
