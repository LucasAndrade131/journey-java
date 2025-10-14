package NivelIniciante.Desafios;

public class Condicional {

    public static void main(String[] args) {

        String nomeNinja1 = "Sasuke";
        int idadeNinja1 = 15;
        String nomeMissao1 = "Salvar Naruto";
        String statusDaMissao1 = "Em Andamento";
        char nivelDaMissao1 = 'C';

        // Verificar nivel da missao e idade do ninja
        if (idadeNinja1 < 14) {
            if (nivelDaMissao1 == 'C' || nivelDaMissao1 == 'D') {
                statusDaMissao1 = "Missao Concluida";
            } else {
                statusDaMissao1 = "Missao nao concluida, voce é muito novo";
            }
        } else {
            statusDaMissao1 = "Missao nao concluida, voce é muito novo";
        }

        String nomeNinja2 = "Minato";
        int idadeNinja2 = 25;
        String nomeMissao2 = "Salvar Konora do Madara";
        String statusDaMissao2 = "Concluido";
        char nivelDaMissao2 = 'A';

        String nomeNinja3 = "Jiraiya";
        int idadeNinja3 = 40;
        String nomeMissao3 = "Salvar Konora do Pain";
        String statusDaMissao3 = "Não concluido";
        char nivelDaMissao3 = 'B';

        System.out.println("--------------------------------");

        System.out.println("Nome do Ninja: " + nomeNinja1);
        System.out.println("Idade do Ninja: " + idadeNinja1);
        System.out.println("Nome da Missao: " + nomeMissao1);
        System.out.println("Status da Missao: " + statusDaMissao1);
        System.out.println("Nivel da Missao: " + nivelDaMissao1);

    }

}
