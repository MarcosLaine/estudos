
public class Apartamento extends Moradia {

    private final int andar;

    public Apartamento(String endereco, int tamanho, int andar) {
        super(endereco, tamanho);
        this.andar = andar;
    } 

    /*
    Apartamento apartamento = new Apartamento("Rua A, 10", 120, 4);
    */

    @Override
    public String tipo() {
        return "Apartamento";
    }

    @Override
    public String resumo() {
        return super.resumo() + " — andar " + andar;
    }

    /*apartamento.resumo() = "Apartamento em Rua B, 20 (65 m², 0 morador(es)) — andar 4" */

    public int getAndar() {
        return andar;
    }
}
