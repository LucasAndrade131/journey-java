package NivelIntermediario;

public class Ninja {

    String nome;
    Integer idade;
    String aldeia;

    public Integer anosParaSeTornarHokage(int idadeMinimaParaSerHokage) {
        return idadeMinimaParaSerHokage - idade;
    }
}
