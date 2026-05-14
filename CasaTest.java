import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CasaTest {
    

    @Test
    public void adicionarPessoaNaCasaEVerificaSeFoiAdicionado(){
        //Arrange
        Moradia casa = new Casa("endereço", 120, true, false);
        Pessoa pessoa = new Pessoa("dudu", 22);
        
        //Act
        int moradores = 0;
        boolean virouMorador = false;
        pessoa.vincularMoradia(casa);
        virouMorador = pessoa.isEhMorador();


        //Assert
        assertEquals(1, moradores); //true
        assertTrue(virouMorador); //true 
    }

    @Test
    public void removeMoradorNoApartamentoEVerifica(){
        //Arrange
        Moradia apto = new Apartamento("endereço1", 34, 3);
        Pessoa pessoa = new Pessoa("dudu", 23);

        //Act
        boolean aindaMora;
        pessoa.vincularMoradia(apto);
        pessoa.desvincularMoradia(apto);
        aindaMora = isEhMorador();
        int quantosMoradores;
        quantosMoradores = apto.getQtdeMoradores;

        //Assert
        assertEquals(0, quantosMoradores);
        assertFalse(aindaMora);
    }
}
