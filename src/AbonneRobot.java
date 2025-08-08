public class AbonneRobot implements Abonne {
    private static int compteur =0;
    private final int id_robot;

    public AbonneRobot() {
        this.id_robot =++compteur;
    }

    @Override
    public void notifier(String statut){
        System.out.println(
                "Je suis le robot " + id_robot + ", je viens de recevoir la notification pour le nouveau statut: "
                        + statut);
        archiverStatut(statut);
    }

    private void archiverStatut(String statut) {
        System.out.println("Le statut a été archivé dans la base de données du robot " + id_robot);

    }
}
