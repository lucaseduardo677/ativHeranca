package main;

public class contaEspecial extends contaBancaria {
    private double lim;

    public contaEspecial(String cli, int num, double saldo, double lim) {
        super(cli, num, saldo);
        this.lim = lim;
    }

    @Override
    public boolean sacar(double val) {
        if (saldo - val < -lim) return false;
        saldo -= val;
        return true;
    }

    @Override
    public String dados() {
        return "Cliente: " + cli
                + " | Conta: " + num
                + " | Saldo: R$" + String.format("%.2f", saldo)
                + " | Tipo: Especial"
                + " | Limite: R$" + String.format("%.2f", lim);
    }
}