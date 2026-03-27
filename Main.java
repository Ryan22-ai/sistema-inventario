package aula_03_tentativa2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Inventario inventario = new Inventario();
        int opcao;

        do {
            System.out.println("==== Inventário ====");
            System.out.println("1. Adicionar item");
            System.out.println("2. Remover item");
            System.out.println("3. Listar item");
            System.out.println("0. Sair");
            System.out.println("====================");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){
                case 1:
                    System.out.println("Qual item deseja adicionar?");
                    String nome = sc.nextLine();
                    System.out.println("Qual a categoria dele?");
                    String categoria = sc.nextLine();
                    System.out.println("Quantos você deseja adicionar?");
                    int quantidade = sc.nextInt();

                    inventario.adicionarItem(nome,categoria,quantidade);
                    break;
                case 2:
                    System.out.println("Qual item deseja remover?");
                    nome = sc.nextLine();

                    inventario.removerItem(nome);
                    break;
                case 3:
                    inventario.listarItem();
                    break;
            }
        } while (opcao != 0);
        sc.close();
    }
}
