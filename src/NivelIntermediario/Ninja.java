package NivelIntermediario;

public class Ninja {

    String nome;
    Integer idade;
    String aldeia;

    // Criar um método publico personalizado
    // o metodo VOID não retorna valor nenhum
    public void ShatiganAtivado() {
        System.out.println("Sharigan Ativado!");
    }

    // o metodo tem Return retorna String
    public String EusouUmNinja() {
        return "Oi, eu sou um ninja!";
    }

    public Integer anosParaSeTornarHokage(int idadeMinimaParaSerHokage) {
        return idadeMinimaParaSerHokage - idade;
    }

}
