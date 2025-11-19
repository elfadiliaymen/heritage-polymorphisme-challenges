package Challenge4;

public class Compte {

    protected String numero;
    protected double solde;

    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    public void verser(double montant) {
        solde += montant;
        System.out.println("Versement : " + montant + " MAD, nouveau solde : " + solde);
    }

    public void retirer(double montant) {
        if (solde >= montant) {
            solde -= montant;
            System.out.println("Retrait : " + montant + " MAD, nouveau solde : " + solde);
        } else {
            System.out.println("Solde insuffisant pour le retrait de " + montant);
        }
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }
}
