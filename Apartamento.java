
public class Apartamento extends Moradia {

    private final int andar;

    public Apartamento(String endereco, int tamanho, int andar) {
        super(endereco, tamanho);
        this.andar = andar;
    }

    @Override
    public String tipo() {
        return "Apartamento";
    }

    @Override
    public String resumo() {
        return super.resumo() + " — andar " + andar;
    }

    public int getAndar() {
        return andar;
    }
}
