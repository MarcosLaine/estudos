
public class Pessoa {

    private final String nome;
    private final int idade;
    private boolean ehMorador;
    private Moradia ondeMora;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.ehMorador = false;
        this.ondeMora = null;
    }

    void vincularMoradia(Moradia moradia) {
        this.ondeMora = moradia;
        this.ehMorador = true;
    }

    void desvincularMoradia(Moradia moradia){
        this.ondeMora = null;
        this.ehMorador = false;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public boolean isEhMorador() {
        return ehMorador;
    }

    public Moradia getOndeMora() {
        return ondeMora;
    }
}
