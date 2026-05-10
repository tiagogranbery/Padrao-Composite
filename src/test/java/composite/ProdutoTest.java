package composite;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProdutoTest {

    @Test
    void deveCriarProduto() {

        Produto produto =
                new Produto("X-Burger", 20);

        assertEquals(
                "X-Burger",
                produto.getNome()
        );

        assertEquals(
                20,
                produto.getPreco()
        );
    }
}