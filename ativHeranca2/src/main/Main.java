package main;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n=== Sistema de Peças ===");
            System.out.println("1 - Cadastrar peça comum");
            System.out.println("2 - Cadastrar peça importada");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            op = sc.nextInt();
            sc.nextLine();

            if (op == 1) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Custo: ");
                float custo = sc.nextFloat();
                System.out.print("Lucro: ");
                float lucro = sc.nextFloat();
                sc.nextLine();
                Peca p = new Peca(nome, custo, lucro);
                System.out.println("\n--- Resultado ---");
                p.exibir();
            } else if (op == 2) {
                System.out.print("Nome: ");
                String nome = sc.nextLine();
                System.out.print("Custo: ");
                float custo = sc.nextFloat();
                System.out.print("Lucro: ");
                float lucro = sc.nextFloat();
                System.out.print("Taxa de importação: ");
                float taxaImp = sc.nextFloat();
                System.out.print("Taxa de frete: ");
                float taxaFrete = sc.nextFloat();
                sc.nextLine();
                PecaImportada pi = new PecaImportada(nome, custo, lucro, taxaImp, taxaFrete);
                System.out.println("\n--- Resultado ---");
                pi.exibir();
            }
        } while (op != 0);

        System.out.println("Encerrando...");
        sc.close();
    }
}