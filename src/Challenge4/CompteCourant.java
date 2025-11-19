package Challenge4;

public class CompteCourant extends Compte {
    private double limiteDecouvert;

    public CompteCourant(String numero, double solde, double limiteDecouvert) {
        super(numero, solde);
        this.limiteDecouvert = limiteDecouvert;
    }

    @Override
    public void retirer(double montant) {
        if (solde + limiteDecouvert >= montant) {
            solde -= montant;
            System.out.println("Retrait : " + montant + " MAD, nouveau solde : " + solde);
        } else {
            System.out.println("Retrait impossible : dépasse la limite de découvert !");
        }
    }
}
