package NivelIntermediario.Desafio;

public class UchihaDesafio extends NinjaDesafio {

    String habilidadeEspecial;

    public void mostrarHabilidadeEspecial() {
        System.out.println("Habilidade Especial: " + habilidadeEspecial);
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Habilidade Especial Sharigan" +
                "");
    }
}
