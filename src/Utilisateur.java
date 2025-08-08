import java.util.ArrayList;
import java.util.List;

public class Utilisateur {
    private final String nom ;
    private final List<Abonne> abonnes=new ArrayList<>() ;

    public Utilisateur(String nom){
        this.nom =nom;
    }
    public void sAbonner(Abonne a){
        abonnes.add(a);
    }

    public void publierStatut(String statut) {
        System.out.println(nom + " publie un nouveau statut: " + statut);
        for (Abonne a : abonnes) {
            a.notifier(statut);
        }
    }
}

