public class Main {
    public static void main(String[] args) {
        Commande commande = new Commande(1, 500.0, 20.0, new LivraisonStandard());

        // 1. Livraison standard
        System.out.println("1. Livraison standard :");
        commande.afficherResume();

        // 2. Livraison express
        System.out.println("\n2. Livraison express :");
        commande.definirStrategie(new LivraisonExpress());
        commande.afficherResume();

        // 3. Livraison gratuite
        System.out.println("\n3. Livraison gratuite :");
        commande.definirStrategie(new LivraisonGratuite());
        commande.afficherResume();

        // 4. Changement dynamique pendant l'exécution
        System.out.println("\n4. Changement dynamique pendant l'exécution :");
        commande.definirStrategie(new LivraisonStandard());
        System.out.println("Total avec Livraison Standard : " + commande.calculerTotal() + " DH");
        commande.definirStrategie(new LivraisonExpress());
        System.out.println("Total avec Livraison Express : " + commande.calculerTotal() + " DH");
    }
}