package main;

public class contaPoupanca extends contaBancaria {
    private int dia;

    public contaPoupanca(String cli, int num, double saldo, int dia) {
        super(cli, num, saldo);
        this.dia = dia;
    }

    public void calcularNovoSaldo(double taxa) {
        saldo += saldo * (taxa / 100.0);
    }

    @Override
    public String dados() {
        return "Cliente: " + cli
                + " | Conta: " + num
                + " | Saldo: R$" + String.format("%.2f", saldo)
                + " | Tipo: Poupanca"
                + " | Dia rendimento: " + dia;
    }
}