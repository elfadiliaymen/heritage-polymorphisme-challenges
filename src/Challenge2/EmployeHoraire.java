package Challenge2;

public class EmployeHoraire extends Employe{

    double heuresTravaillees;
    double tauxHoraire;

    public EmployeHoraire(String nom, double heuresTravaillees, double tauxHoraire) {
        super(nom, 0);
        this.heuresTravaillees = heuresTravaillees;
        this.tauxHoraire = tauxHoraire;
    }

    @Override
    public double calculerSalaire() {
        return heuresTravaillees * tauxHoraire;
    }
}
