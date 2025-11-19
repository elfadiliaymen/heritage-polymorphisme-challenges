import Challenge2.Employe;
import Challenge2.EmployeCommission;
import Challenge2.EmployeHoraire;
import Challenge3.Animal;
import Challenge3.Chat;
import Challenge3.Chien;
import Challenge3.Vache;
import Challenge4.CompteCourant;
import Challenge4.CompteEpargne;
import Challenge5.Paiement;
import Challenge5.PaiementCarte;
import Challenge5.PaiementCash;
import Challenge5.PaiementVirement;
import Challenge6.Camion;
import Challenge6.Moto;
import Challenge6.Vehicule;
import Challenge6.Voiture;
import challenge1.Cercle;
import challenge1.Forme;
import challenge1.Rectangle;
import challenge1.Triangle;
import challenge9.*;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//challenge5
    public static void traiterPaiement(Paiement p, double montant) {
        p.effectuerPaiement(montant);
    }
    public static void main(String[] args) {


        Forme[] formes = {
                new Cercle(3),
                new Rectangle(4 , 6),
                new Triangle(5,2)
        };


        for (Forme f : formes) {
            System.out.println("Aire : " + f.calculerAire());
        }


        System.out.println("        ");
        System.out.println("        ");
        System.out.println("        ");

        Employe[] liste = {
                new Employe("A", 2000),
                new EmployeHoraire("B", 160, 12),
                new EmployeCommission("C", 1500, 5000, 0.05),

        };

        for (Employe e : liste) {
            System.out.println(e.nom + " gagne : " + e.calculerSalaire() + " €");
        }

        System.out.println("        ");
        System.out.println("        ");
        System.out.println("        ");




    List<Animal> animaux = new ArrayList<>();
    animaux.add(new Chien());
    animaux.add(new Chat());
    animaux.add(new Vache());

  for (Animal a : animaux) {
        a.faireSon();
        a.manger();
        System.out.println();
    }




        System.out.println("        ");
        System.out.println("        ");
        System.out.println("        ");


            CompteCourant courant = new CompteCourant("CC001", 500, 200);
            CompteEpargne epargne = new CompteEpargne("CE001", 1000, 5);

            System.out.println("Compte Courant ");
            courant.retirer(600);
            courant.retirer(200);

            System.out.println("Compte Epargne ");
            epargne.appliquerInteret();
            epargne.verser(100);
            epargne.retirer(50);



        System.out.println("        ");
        System.out.println("        ");
        System.out.println("        ");

        List<Paiement> paiements = new ArrayList<>();
        paiements.add(new PaiementCarte());
        paiements.add(new PaiementCash());
        paiements.add(new PaiementVirement());


        double[] montants = {100, 50, 200};

        System.out.println("Traitement des paiements");
        for (int i = 0; i < paiements.size(); i++) {
            traiterPaiement(paiements.get(i), montants[i]);
        }


        System.out.println("        ");
        System.out.println("        ");
        System.out.println("        ");

        //6
        System.out.println("challenge 6 -------");
        List<Vehicule> vehicules = new ArrayList<>();
        vehicules.add(new Voiture("Toyota", "Corolla", 50, 5.5));
        vehicules.add(new Moto("Yamaha", "MT-07", 14, 4));
        vehicules.add(new Camion("Volvo", "FH", 300, 30));

        for (Vehicule v : vehicules) {
            v.demarrer();
            System.out.println("Autonomie : " + v.calculerAutonomie() + " km");
        }


        System.out.println("        ");
        System.out.println("        ");
        System.out.println("        ");
        //9
        Document[] docs = new Document[3];
        docs[0] = new PDF("rapport.pdf");
        docs[1] = new Word("lettre.docx");
        docs[2] = new Image("photo.jpg");

        for (Document d : docs) {
            d.afficher();
        }
    }
    }
