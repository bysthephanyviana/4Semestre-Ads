public class Pessoa {

    private String nome;

    // Construtor padrão (vazio)
    public Pessoa() {
    }

    // Construtor com todos os parâmetros
    public Pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                '}';
    }
}
