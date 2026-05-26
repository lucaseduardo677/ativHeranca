package main;

public class Peca {
    String nome;
    float custo;
    float lucro;

    Peca() {}

    Peca(String nome, float custo, float lucro) {
        this.nome = nome;
        this.custo = custo;
        this.lucro = lucro;
    }

    float calcularPreco() {
        return custo + lucro;
    }

    void exibir() {
        System.out.println("Nome:   " + nome);
        System.out.println("Custo:  R$ " + custo);
        System.out.println("Lucro:  R$ " + lucro);
        System.out.println("Preço:  R$ " + calcularPreco());
    }
}