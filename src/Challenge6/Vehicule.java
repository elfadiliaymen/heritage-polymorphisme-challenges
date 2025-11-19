package Challenge6;

public class Vehicule {
    protected String marque;
    protected String modele;

    public Vehicule(String marque, String modele) {
        this.marque = marque;
        this.modele = modele;
    }

    public void demarrer() {
        System.out.println("Le véhicule démarre...");
    }


    public double calculerAutonomie() {
        return 0;
    }
}