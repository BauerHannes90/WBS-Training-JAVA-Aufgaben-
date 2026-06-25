import java.util.Random;

public class Auto
    {
        private String marke;
        private  int verbrauch;
        private int leistung;

        //ARRAY mit Marken
        private static String[] autoMarken =
                {"Toyota", "Volkswagen", "Ford", "Honda", "Chevrolet",
                "Nissan", "BMW", "Mercedes-Benz", "Hyundai", "Audi",
                "Kia", "Renault", "Peugeot", "Fiat", "Mazda",
                "Subaru", "Tesla", "Volvo", "Lexus", "Jaguar",
                "Porsche", "Land Rover", "Mitsubishi", "Suzuki", "Ferrari"};

        public Auto()
            {
                Random rand = new Random();

                marke = autoMarken[rand.nextInt(autoMarken.length)];
                verbrauch = rand.nextInt(15) + 5; // von 5 bis 19 Liter
                leistung = rand.nextInt(250) + 50; // von 50 bis 299 PS
        }
        //FUNKTION
        public void ausgabe()
            {
                System.out.println("  Marke des Autos: " + marke);
                System.out.println("  Verbrauch: " + verbrauch + "L");
                System.out.println("  Leistung: " + leistung + " PS");
            }

    }
