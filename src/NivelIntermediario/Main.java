package NivelIntermediario;

public class Main {
    public static void main(String[] args) {

        Uzumaki naruto = new Uzumaki();
        naruto.nome = "Naruto";
        naruto.idade = 17;
        naruto.aldeia = "Konoha";
        naruto.ModoSabio();;

        Uchiha sasuke = new Uchiha();
        sasuke.nome = "Sasuke";
        sasuke.idade = 17;
        sasuke.aldeia = "Konoha";
        sasuke.ShariganAtivado();

        Hanuro sakura = new Hanuro();
        sakura.nome = "Sakura";
        sakura.idade = 18;
        sakura.aldeia = "Konoha";
        sakura.AtivarCura();

        Hyuga hinata = new Hyuga();
        hinata.nome = "Hinata";
        hinata.idade = 16;
        hinata.aldeia = "Konoha";
        hinata.ByakuganAtivado();

        Boruto boruto = new Boruto();
        boruto.nome = "Boruto Hyuga Uzumaki";
        boruto.aldeia = "Aldeia da folha";
        boruto.idade = 9;

        boruto.ModoSabio();
        boruto.AtivarOKarma();
        boruto.AtivarJougan();
    }
}
