package NivelIntermediario.Desafio;

public class NinjaDesafio {

    String nome;
    Integer idade;
    String missao;
    String nivelDificuldade;
    String statusMissao;


    public void mostrarInformacoes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Missão: " + missao);
        System.out.println("Nível de Dificuldade: " + nivelDificuldade);
        System.out.println("Status da Missão: " + statusMissao);
    }

    public void executarHabilidadeEspecial() {
        System.out.println(nome + " está executando uma habilidade especial!");
    }
}
