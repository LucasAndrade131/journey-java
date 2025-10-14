package NivelIniciante.Condicoes;

public class LacosDeRepeticao {
    /*
     * Lacos de Repetiçao: Vao repetir infinitamente ou ate voce atingir o parametro desejado
     * WHILE = FOR
     * */

    // While
    // while (condicao) {Tudo aqui vai acontecer}

    public static void main(String[] args) {

        int numeroDeClones = 39;
        int numeroMaximoDeClones = 40;

//        while (numeroDeClones <= numeroMaximoDeClones) {
//            numeroDeClones++;
//            System.out.println("O naruto fez um clone");
//        }

        for (int i = 39; i < 40; i++) {
            System.out.println("O naruto fez um clone " + i);
        }
    }
}
