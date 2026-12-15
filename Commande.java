public class Commande {
    private int numero;
    private double montant;
    private double distance;
    private StrategieLivraison strategie;

    public Commande(int numero, double montant, double distance, StrategieLivraison strategie) {
        this.numero = numero;
        this.montant = montant;
        this.distance = distance;
        this.strategie = strategie;
    }

    public void definirStrategie(StrategieLivraison s) {
        this.strategie = s;
        System.out.println("-> Mode de livraison changé vers : " + s.getClass().getSimpleName());
    }

    public double calculerFrais() {
        if (strategie == null) {
            return 0.0;
        }
        return strategie.calculerFrais(distance);
    }

    public double calculerTotal() {
        return montant + calculerFrais();
    }

    public void afficherResume() {
        System.out.println("Commande n°" + numero
                + " | Montant : " + montant + " DH"
                + " | Distance : " + distance + " km"
                + " | Frais : " + calculerFrais() + " DH"
                + " | Total : " + calculerTotal() + " DH");
    }
}