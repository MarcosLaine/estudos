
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
