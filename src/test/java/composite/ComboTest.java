package composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComboTest {

    @Test
    void deveSomarPrecoCombo() {

        Combo combo = new Combo("Combo");

        combo.adicionar(
                new Produto("Hamburguer", 20)
        );

        combo.adicionar(
                new Produto("Batata", 10)
        );

        assertEquals(
                30,
                combo.getPreco()
        );
    }
}