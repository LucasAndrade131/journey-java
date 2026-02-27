package NivelIntermediario.Desafio2;


public class NinjaAvancado extends NinjaDesafio2 {

    String especialidade;

    public void mostrarEspecialidade() {
        System.out.println("Especialidade: " + especialidade);
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Habilidade Especial : " +
                "");
    }

}
