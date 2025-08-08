
public class Main {
    public static void main(String[] args) {
        Utilisateur u =new Utilisateur("Arshe");
        Abonne testh1 =new AbonneHumain("Kartik");
        Abonne testh2 =new AbonneHumain("Mahmoud");
        Abonne testr1 =new AbonneRobot();
        Abonne testr2 =new AbonneRobot();
        Abonne testr3 =new AbonneRobot();
        u.sAbonner(testh1);
        u.sAbonner(testh2);
        u.sAbonner(testr1);
        u.sAbonner(testr2);
        u.sAbonner(testr3);

        u.publierStatut("Hello, ceci est mon nouveau statut !");
    }
}
