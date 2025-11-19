package Challenge5;


public class PaiementVirement extends Paiement {

    @Override
    public void effectuerPaiement(double montant) {
        System.out.println("Paiement par virement : " + montant + " MAD effectué.");
    }
}