package NivelIntermediario.Desafio;

public class MainDesafio {
    public static void main(String[] args) {
        UchihaDesafio sasuke = new UchihaDesafio();
        sasuke.nome = "Sasuke Uchiha";
        sasuke.idade = 17;
        sasuke.missao = "Resgatar Naruto";
        sasuke.nivelDificuldade = "Alta";
        sasuke.statusMissao = "Em andamento";
        sasuke.habilidadeEspecial = "Sharingan";

        sasuke.mostrarInformacoes();
    }
}
