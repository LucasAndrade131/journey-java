package NivelIntermediario;

public class Main {
    public static void main(String[] args) {
        Ninja ninja1 = new Ninja();
        ninja1.nome = "Naruto";
        ninja1.idade = 16;
        ninja1.aldeia = "Konoha";

        Ninja ninja2 = new Ninja();
        ninja2.nome = "Sasuke";
        ninja2.idade = 17;
        ninja2.aldeia = "Konoha";

        //aplicando métodos ao objeto
        ninja2.ShatiganAtivado();
        String chamandoMetodo = ninja2.EusouUmNinja();
        System.out.println(chamandoMetodo);

        int  quantoTempoFalta = ninja2.anosParaSeTornarHokage(50);
        System.out.println("Você tem: " + ninja2.idade + " entao falta no minimo? " + quantoTempoFalta);

        Ninja ninja3 = new Ninja();
        ninja3.nome = "Sakura";
        ninja3.idade = 16;
        ninja3.aldeia = "Konoha";

        Ninja[] ninjas = new Ninja[3];
        ninjas[0] = ninja1;
        ninjas[1] = ninja2;
        ninjas[2] = ninja3;

/*        for (int i = 0; i < ninjas.length; i++) {
//            System.out.println("Nome: " + ninjas[i].nome);
//            System.out.println("Idade: " + ninjas[i].idade);
//            System.out.println("Aldeia: " + ninjas[i].aldeia);
//            System.out.println("---------------------");
     }*/
    }
}
