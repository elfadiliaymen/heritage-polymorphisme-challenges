package challenge9;


    public class Document {
        protected String nom;

        public Document(String nom) {
            this.nom = nom;
        }

        public void afficher() {
            System.out.println("Affichage générique du document : " + nom);
        }
    }

