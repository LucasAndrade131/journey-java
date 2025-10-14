package NivelIniciante.Array;

public class Array {
    public static void main(String[] args) {

        // Arrays sao tipo referencia
        // String inicia com null
        String[] ninjas = {"Naruto", "Sasuke", "Sakura", "Kakashi", "Hinata"};

        //Redeclarar o array
        ninjas = new String[7];
        ninjas[0] = "Hashirama";
        ninjas[1] = "Tobirama";
        ninjas[2] = "Hiruzen";
        ninjas[3] = "Minato";
        ninjas[4] = "Tsunade";
        ninjas[5] = "Kakashi";
        ninjas[6] = "Naruto";

        System.out.println(ninjas[8]);
        // int incia valor 0
        int[] idade = new int[2];
        idade[0] = 16;

        // inicia como false
        boolean[] verdadeiroFalso = new boolean[2];
//        System.out.println(idade[1]);

        // Acessando elementos do array
//        System.out.println("Primeiro ninja: " + ninjas[0]);
//        System.out.println("Segundo ninja: " + ninjas[1]);

        // Modificando um elemento do array
        ninjas[2] = "Ino  Intrusa";
//        System.out.println("Ninja modificado: " + ninjas[2]);

        // Iterando sobre o array
        System.out.println("Todos os ninjas:");
        for (String ninja : ninjas) {
            System.out.println(ninja);
        }
    }
}
