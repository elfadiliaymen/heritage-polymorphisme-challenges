package challenge9;


public class Word extends Document {

    public Word(String nom) {
        super(nom);
    }

    @Override
    public void afficher() {
        System.out.println("Affichage du document Word : " + nom);
    }
}