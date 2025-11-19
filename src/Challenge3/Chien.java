package Challenge3;

    public class Chien extends Animal {
        @Override
        public void faireSon() {
            System.out.println("Le chien aboie : Wouf !");
        }

        @Override
        public void manger() {
            System.out.println("Le chien mange des croquettes.");
        }
    }

