package NivelIntermediario.Desafio2;

public class MainDesafio2 {
    public static void main(String[] args) {
        NinjaBasico ninjaBasico = new NinjaBasico();
        ninjaBasico.nome = "Naruto Uzumaki";
        ninjaBasico.idade = 16;
        ninjaBasico.habilidade = "Rasengan";

        NinjaAvancado ninjaAvancado = new NinjaAvancado();
        ninjaAvancado.nome = "Sasuke Uchiha";
        ninjaAvancado.idade = 17;
        ninjaAvancado.habilidade = "Chidori";
        ninjaAvancado.especialidade = "Sharingan";

        System.out.println("=== Ninja Básico ===");
        ninjaBasico.mostrarInformacoes();
        ninjaBasico.executarHabilidadeEspecial();

        System.out.println("\n=== Ninja Avançado ===");
        ninjaAvancado.mostrarInformacoes();
        ninjaAvancado.mostrarEspecialidade();
        ninjaAvancado.executarHabilidadeEspecial();
    }
}
