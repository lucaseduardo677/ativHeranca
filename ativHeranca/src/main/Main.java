package main;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<contaBancaria> contas = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static contaBancaria atual = null;

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n========= BANCO =========");
            if (atual != null)
                System.out.println(" Conta ativa: " + atual.num + " (" + atual.cli + ")");
            System.out.println(" 1  Nova conta");
            System.out.println(" 2  Sacar");
            System.out.println(" 3  Depositar");
            System.out.println(" 4  Rendimento poupanca");
            System.out.println(" 5  Ver contas");
            System.out.println(" 0  Sair");
            System.out.println("=========================");
            System.out.print("Opcao: ");
            op = lerInt();
            System.out.println();
            switch (op) {
                case 1: novaConta();  break;
                case 2: sacar();      break;
                case 3: depositar();  break;
                case 4: rendimento(); break;
                case 5: verContas();  break;
                case 0: System.out.println(" "); break;
                default: System.out.println("Opção inválida.");
            }
            if (op != 0) pausar();
        } while (op != 0);
    }

    static void novaConta() {
        System.out.print("Nome do cliente: ");
        String cli = sc.nextLine().trim();
        System.out.print("Número da conta: ");
        int num = lerInt();

        if (buscar(num) != null) {
            System.out.println("Conta " + num + " já existe.");
            return;
        }

        System.out.print("Saldo inicial: R$ ");
        double saldo = lerDouble();
        System.out.println(" 1  Normal   2  Poupança   3  Especial");
        System.out.print("Tipo: ");
        int tipo = lerInt();

        switch (tipo) {
            case 1:
                contas.add(new contaBancaria(cli, num, saldo));
                System.out.println("Conta normal criada com sucesso.");
                break;
            case 2:
                System.out.print("Dia de rendimento (1-28): ");
                int dia = lerInt();
                contas.add(new contaPoupanca(cli, num, saldo, dia));
                System.out.println("Conta poupança criada com sucesso.");
                break;
            case 3:
                System.out.print("Limite de crédito: R$ ");
                double lim = lerDouble();
                contas.add(new contaEspecial(cli, num, saldo, lim));
                System.out.println("Conta especial criada com sucesso.");
                break;
            default:
                System.out.println("Inválido.");
        }
    }

    static void sacar() {
        contaBancaria c = pedirConta();
        if (c == null) return;
        System.out.print("Valor a sacar: R$ ");
        double val = lerDouble();
        if (c.sacar(val))
            System.out.println("Saque de R$" + String.format("%.2f", val)
                    + " realizado. Novo saldo: R$" + String.format("%.2f", c.saldo));
        else
            System.out.println("Saldo insuficiente.");
    }

    static void depositar() {
        contaBancaria c = pedirConta();
        if (c == null) return;
        System.out.print("Valor a depositar: R$ ");
        double val = lerDouble();
        c.depositar(val);
        System.out.println("Deposito de R$" + String.format("%.2f", val)
                + " realizado. Novo saldo: R$" + String.format("%.2f", c.saldo));
    }

    static void rendimento() {
        boolean achou = false;
        for (contaBancaria c : contas)
            if (c instanceof contaPoupanca) { achou = true; break; }
        if (!achou) { System.out.println("Nenhuma conta poupança cadastrada."); return; }

        System.out.print("Taxa de rendimento (%): ");
        double taxa = lerDouble();
        System.out.println("\n--- Poupanças atualizadas ---");
        for (contaBancaria c : contas) {
            if (c instanceof contaPoupanca) {
                contaPoupanca cp = (contaPoupanca) c;
                cp.calcularNovoSaldo(taxa);
                System.out.println(cp.dados());
            }
        }
    }

    static void verContas() {
        if (contas.isEmpty()) { System.out.println("Nenhuma conta cadastrada."); return; }
        System.out.println("--- Contas cadastradas (" + contas.size() + ") ---");
        for (contaBancaria c : contas) System.out.println(c.dados());
    }

    static contaBancaria pedirConta() {
        while (true) {
            if (atual != null) {
                System.out.println("Conta ativa: " + atual.num + " (" + atual.cli + ")");
                System.out.print("Número da conta (Enter para manter, 0 para cancelar): ");
            } else {
                System.out.print("Número da conta (0 para cancelar): ");
            }

            String inp = sc.nextLine().trim();

            if (inp.isEmpty() && atual != null) return atual;

            int num;
            try { num = Integer.parseInt(inp); }
            catch (NumberFormatException e) { System.out.println("Entrada invalida."); continue; }

            if (num == 0) { System.out.println("Operação cancelada."); return null; }

            contaBancaria c = buscar(num);
            if (c != null) { atual = c; return atual; }

            System.out.println("Conta " + num + " não encontrada. Tente novamente.");
        }
    }

    static contaBancaria buscar(int num) {
        for (contaBancaria c : contas)
            if (c.num == num) return c;
        return null;
    }

    static void pausar() {
        System.out.print("\nEnter para voltar ao menu...");
        sc.nextLine();
    }

    static int lerInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Valor invalido, tente de novo: "); }
        }
    }

    static double lerDouble() {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim().replace(",", ".")); }
            catch (NumberFormatException e) { System.out.print("Valor invalido, tente de novo: "); }
        }
    }
}