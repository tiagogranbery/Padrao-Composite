package composite;

public class Main {

    public static void main(String[] args) {

        System.out.println(
                "=== COMPOSITE - HAMBURGUERIA ==="
        );

        // Produtos individuais
        Produto hamburguer =
                new Produto("X-Bacon", 25.0);

        Produto batata =
                new Produto("Batata Frita", 10.0);

        Produto refrigerante =
                new Produto("Refrigerante", 8.0);

        // Combo principal
        Combo comboMaster =
                new Combo("Combo Master");

        comboMaster.adicionar(hamburguer);
        comboMaster.adicionar(batata);
        comboMaster.adicionar(refrigerante);

        // Mini combo
        Combo sobremesa =
                new Combo("Combo Sobremesa");

        sobremesa.adicionar(
                new Produto("Milk Shake", 15.0)
        );

        sobremesa.adicionar(
                new Produto("Cookie", 6.0)
        );

        // Adicionando combo dentro de combo
        comboMaster.adicionar(sobremesa);

        // Exibindo tudo
        comboMaster.exibir();
    }
}