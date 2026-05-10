package composite;

import java.util.ArrayList;
import java.util.List;

public class Combo implements Item {

    private String nome;

    private List<Item> itens =
            new ArrayList<>();

    public Combo(String nome) {
        this.nome = nome;
    }

    public void adicionar(Item item) {
        itens.add(item);
    }

    public void remover(Item item) {
        itens.remove(item);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {

        double total = 0;

        for (Item item : itens) {
            total += item.getPreco();
        }

        return total;
    }

    @Override
    public void exibir() {

        System.out.println(
                "\nCombo: " + nome
        );

        for (Item item : itens) {
            item.exibir();
        }

        System.out.println(
                "Total: R$ " + getPreco()
        );
    }
}