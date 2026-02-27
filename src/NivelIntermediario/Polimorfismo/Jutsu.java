package NivelIntermediario.Polimorfismo;

public class Jutsu {
    String nome;
    Integer idade;
    String aldeia;

    // Método que será sobrescrito pelas subclasses
    public void executar() {
        System.out.println("Executando um Jutsu genérico.");
    }
}
