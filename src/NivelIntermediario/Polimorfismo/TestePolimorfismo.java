package NivelIntermediario.Polimorfismo;

public class TestePolimorfismo {
    public static void main(String[] args) {
        // Criação de objetos das classes derivadas usando polimorfismo
        Jutsu jutsu1 = new Katon(); // Jutsu de Fogo
        Jutsu jutsu2 = new Fuuton(); // Jutsu de Vento

        // Chamando o método executar para cada tipo de Jutsu
        jutsu1.executar();
        jutsu2.executar();
    }
}
