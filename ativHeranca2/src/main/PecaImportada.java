package main;

public class PecaImportada extends Peca {
    float taxaImp;
    float taxaFrete;

    PecaImportada() {}

    PecaImportada(String nome, float custo, float lucro, float taxaImp, float taxaFrete) {
        super(nome, custo, lucro);
        this.taxaImp = taxaImp;
        this.taxaFrete = taxaFrete;
    }

    @Override
    float calcularPreco() {
        return super.calcularPreco() + taxaImp + taxaFrete;
    }

    @Override
    void exibir() {
        System.out.println("Nome:               " + nome);
        System.out.println("Custo:              R$ " + custo);
        System.out.println("Lucro:              R$ " + lucro);
        System.out.println("Taxa de importação: R$ " + taxaImp);
        System.out.println("Taxa de frete:      R$ " + taxaFrete);
        System.out.println("Preço final:        R$ " + calcularPreco());
    }
}