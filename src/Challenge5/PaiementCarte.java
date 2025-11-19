package Challenge5;


    public class PaiementCarte extends Paiement {

        @Override
        public void effectuerPaiement(double montant) {
            System.out.println("Paiement par carte : " + montant + " MAD effectué.");
        }
    }
