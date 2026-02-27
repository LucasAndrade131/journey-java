package NivelIntermediario.Desafio2;

public class NinjaDesafio2 {

    String nome;
    Integer idade;
    String habilidade;

    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Habilidade: " + habilidade);
    }

    public void executarHabilidadeEspecial() {
        System.out.println(nome + " está executando sua habilidade especial: " + habilidade + "!");
    }

}
