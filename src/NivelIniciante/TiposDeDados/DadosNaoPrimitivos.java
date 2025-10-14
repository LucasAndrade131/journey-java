package NivelIniciante.TiposDeDados;

public class DadosNaoPrimitivos {

    public static void main(String[] args) {
        /*
         * Dados nao primitivos: String, NivelIniciante.Array, Class, enum
         * Objetivo: Criar um ninja, e atribuir metodos a ele.
         * */

        // Declarando a variavel como NARUTO UZUMAKI
        String name = "Naruto Uzumaki";
        String nameUpperCase = name.toUpperCase();
        System.out.println("Esse texto esta em CAPSLOCK: " + nameUpperCase);
        System.out.println("Esse texto esta normal: " + name);

        String aldeia = "ALDEIA DA FOLHA";
        String aldeiaLowerCase = aldeia.toLowerCase();
        System.out.println(aldeiaLowerCase);


    }
}
