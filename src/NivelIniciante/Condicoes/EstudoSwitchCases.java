package NivelIniciante.Condicoes;

import java.util.Scanner;

public class EstudoSwitchCases {

    public static void main(String[] args) {
        /*
         * SwitchCases: Que servem para gerar casos especificos
         * Objetivo: Pedir pro usuario escolher entre os Ninjas
         * switchCase
         * */


        // Pedir para o usuario
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha um personagem: ");
        System.out.println("1 - Naruto Uzumaki");
        System.out.println("2 - Sasuke Uchiha");
        System.out.println("3 - Kakashi Hatage");

        // pedir para o user escolher i, das opcoes

        int escolhaDoUsuario = scanner.nextInt();

        System.out.println("Você digitou o  numero: " + escolhaDoUsuario);

        // Reacao ao escolher o personagem
        switch (escolhaDoUsuario) {
            case 1:
                System.out.println("Você escolheu: Naruto Uzumaki ");
                break;
            case 2:
                System.out.println("Você escolheu: Sasuke Uchiha ");
                break;
            case 3:
                System.out.println("Você escolheu: Kakashi Hatage ");
                break;
                //caso não tenha nenhum caso que bate
            default:
                System.out.println("Voce não digitou uma reposta valida! Tente Novamente" );
            }

        //fecha a caixa
        scanner.close();
    }
}
