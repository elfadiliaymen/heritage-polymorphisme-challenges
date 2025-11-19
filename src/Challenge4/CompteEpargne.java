package Challenge4;

public class CompteEpargne extends Compte {
    private double tauxInteret;

    public CompteEpargne(String numero, double solde, double tauxInteret) {
        super(numero, solde);
        this.tauxInteret = tauxInteret;
    }

    public void appliquerInteret() {
        double interet = solde * tauxInteret / 100;
        solde += interet;
        System.out.println("Intérêt appliqué : " + interet + " MAD, nouveau solde : " + solde);
    }
}