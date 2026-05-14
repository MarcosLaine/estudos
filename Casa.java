
public class Casa extends Moradia {

    private final boolean temQuintal;
    private final boolean temPorao;

    public Casa(String endereco, int tamanho, boolean temQuintal, boolean temPorao) {
        super(endereco, tamanho);
        this.temQuintal = temQuintal;
        this.temPorao = temPorao;
    }

    @Override
    public String tipo() {
        return "Casa";
    }


    /*casa.resumo() = "Casa em Rua A, 10 (120 m², 0 morador(es)) — quintal: sim, porão: não" */
    @Override
    public String resumo() {
        return super.resumo()
                + " — quintal: "
                + (temQuintal ? "sim" : "não")
                + ", porão: "
                + (temPorao ? "sim" : "não");
    }

    public boolean isTemQuintal() {
        return temQuintal;
    }

    public boolean isTemPorao() {
        return temPorao;
    }
}
