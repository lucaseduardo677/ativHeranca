package main;

public class contaBancaria {
    protected String cli;
    protected int num;
    protected double saldo;

    public contaBancaria(String cli, int num, double saldo) {
        this.cli = cli;
        this.num = num;
        this.saldo = saldo;
    }

    public boolean sacar(double val) {
        if (saldo - val < 0) return false;
        saldo -= val;
        return true;
    }

    public void depositar(double val) {
        saldo += val;
    }

    public String dados() {
        return "Cliente: " + cli
                + " | Conta: " + num
                + " | Saldo: R$" + String.format("%.2f", saldo)
                + " | Tipo: Normal";
    }
}