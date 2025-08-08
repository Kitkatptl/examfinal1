public class AbonneHumain implements Abonne {
    private final String nom_utilisateur;

    public AbonneHumain(String nom_utilisateur){
        this.nom_utilisateur =nom_utilisateur;
    }

    @Override
    public void notifier(String statut){
        System.out.println("Je suis un humain, mon nom d'utilisateur est \"" + nom_utilisateur +
                        "\". Je viens de recevoir la notification pour le nouveau statut: " + statut);
        liker();
    }

    private void liker() {
        System.out.println(nom_utilisateur + " a liké le statut.");
    }
}
