
public class Moradia {

    private int qtdeMoradores;
    private final String endereco;
    private final int tamanho;


    public Moradia(String endereco, int tamanho) {
        this.endereco = endereco;
        this.tamanho = tamanho;
        this.qtdeMoradores = 0;
    }

    public String tipo() {
        return "Moradia";
    }

    public void adicionarMorador(Pessoa pessoa) {
        if (pessoa.getOndeMora() != null) {
            System.out.println("pessoa já mora em algum lugar");
            return;
        }
        pessoa.vincularMoradia(this);
        qtdeMoradores++;
    }

    public void removerMorador(Pessoa pessoa){
        pessoa.desvincularMoradia(this);
        qtdeMoradores--;
    }

    

    public int getQtdeMoradores() {
        return qtdeMoradores;
    }

    public String getEndereco() {
        return endereco;
    }

    public int getTamanho() {
        return tamanho;
    }


    public String resumo() {
        return tipo() + " em " + endereco + " (" + tamanho + " m², " + qtdeMoradores + " morador(es))";
    }

    // moradia.resumo() = "Moradia em Rua A, 10 (120 m², 0 morador(es))"
}
