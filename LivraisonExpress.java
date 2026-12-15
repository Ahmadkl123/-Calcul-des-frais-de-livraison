public class LivraisonExpress implements StrategieLivraison {
    @Override
    public double calculerFrais(double distance) {
        return 30.0;
    }
}