import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        Moradia casa = new Casa("Rua A, 10", 120, true, false);
        Moradia apto = new Apartamento("Rua B, 20", 65, 4);

        Pessoa ana = new Pessoa("Ana", 30);
        Pessoa dudu = new Pessoa("dudu", 25);

        casa.adicionarMorador(ana);
        apto.adicionarMorador(dudu);

        List<Moradia> moradias = new ArrayList<>(); 
        moradias.add(casa);
        moradias.add(apto);

        for (Moradia m : moradias) {
            System.out.println(m.tipo() + " | " + m.resumo());
            if (m instanceof Casa) {
                Casa c = (Casa) m;
                System.out.println("   (detalhe) quintal: " + (c.isTemQuintal() ? "sim" : "não"));
            } else if (m instanceof Apartamento) {
                Apartamento a = (Apartamento) m;
                System.out.println("   (detalhe) andar: " + a.getAndar());
            }
        }

        System.out.println();
        System.out.println(ana.getNome() + " mora em: " + ana.getOndeMora().tipo() + " — " + ana.getOndeMora().getEndereco());
    }
}
