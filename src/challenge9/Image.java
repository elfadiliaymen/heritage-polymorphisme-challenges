package challenge9;

public class Image extends Document {

    public Image(String nom) {
        super(nom);
    }

    @Override
    public void afficher() {
        System.out.println("Affichage de l'image : " + nom);
    }
}