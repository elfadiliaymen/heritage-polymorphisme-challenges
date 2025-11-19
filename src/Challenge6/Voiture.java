package Challenge6;


public class Voiture extends Vehicule {
    private double reservoir;
    private double conso;

    public Voiture(String marque, String modele, double reservoir, double conso) {
        super(marque, modele);
        this.reservoir = reservoir;
        this.conso = conso;
    }

    @Override
    public void demarrer() {
        System.out.println("La voiture " + marque + " " + modele + " démarre.");
    }

    @Override
    public double calculerAutonomie() {
        return (reservoir / conso) * 100;
    }
}