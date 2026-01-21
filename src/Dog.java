
    public class Dog {
        private final String name;
        private int alter;
        private final double Gewicht;


        public Dog(String name, int alter, double Gewicht) {
            this.name = name;
            this.alter = alter;
            this.Gewicht = Gewicht;

        }

        public String getName() {
            return name;
        }

        public int getAlter() {
            return alter;
        }

        public double getGewicht() {
            return Gewicht;
        }

        public void bark() {
            System.out.println(this.name + " bellt.");

        }

        public void eat() {
            System.out.println(this.name + " frisst.");

        }

        public void celebrateBirthday() {
            this.alter++;
            System.out.println(this.name + " feiert seinen Geburtstag und ist jetzt " + this.alter
                    + " Jahre alt.");
        }
        public static void main(String[] args) {
            Dog d = new Dog("Dog", 10, 12.5);
            d.bark();
            d.eat();
            d.celebrateBirthday();

            System.out.println("Gewicht: " + d.getGewicht());
        }
    }
