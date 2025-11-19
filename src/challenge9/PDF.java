package challenge9;

public class PDF extends Document {

    public PDF(String nom) {
        super(nom);
    }

    @Override
    public void afficher() {
        System.out.println("Affichage du PDF : " + nom);
    }
}