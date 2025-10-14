package NivelIniciante.Desafios;

import java.util.Scanner;

public class Desafio {

    public static void main(String[] args) {

        //NivelIniciante.Array
        String[] ninjas = new String[10];

        //Contadores
        int totalNinjas = 0;
        int resposta = 0;

        //Entrada de dados
        Scanner entrada = new Scanner(System.in);
        while (resposta != 4) {

            // MENU
            System.out.println("\n===== Menu Ninja =====");
            System.out.println("1. Cadastrar Ninja");
            System.out.println("2. Listar Ninjas");
            System.out.println("3. Remover");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            resposta = entrada.nextInt();
            entrada.nextLine();

            switch (resposta) {
                case 1:
                    System.out.print("Digite o nome do ninja que deseja cadastrar: ");
                    String nome = entrada.nextLine();
                    if (totalNinjas < ninjas.length) {
                        ninjas[totalNinjas] = nome;
                        totalNinjas++;
                        System.out.println("Ninja Cadastrado");
                    }
                    else {
                        System.out.println("Limite excedido");
                    }
                    break;
                case 2:
                    System.out.println("Todos os ninjas: ");
                    for (int i = 0; i < totalNinjas; i++) {
                        System.out.println(ninjas[i]);
                    }
                    break;
                case 3:
                    for (int i = 0; i < totalNinjas; i++) {
                        System.out.println("Removido: " + ninjas[i]);
                    }
                    ninjas[totalNinjas - 1] = null;
                    totalNinjas--;
                    break;
                case 4:
                    System.out.println("Saindo do programa...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
        entrada.close();
    }

}
