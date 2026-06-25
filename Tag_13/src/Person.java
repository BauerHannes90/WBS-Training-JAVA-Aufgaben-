import java.util.Random;

public class Person
    {
        private String vorname;
        private Auto auto;

        // ARRAY mit Vornamen

        private static String[] vornamen = {
                "Emma", "Liam", "Sophia", "Noah", "Olivia",
                "Ava", "Elijah", "Isabella", "Lucas", "Mason",
                "Mia", "Amelia", "Ethan", "Harper", "James",
                "Charlotte", "Alexander", "Evelyn", "Henry", "Abigail",
                "Michael", "Emily", "Daniel", "Scarlett", "Matthew",
                "Sebastian", "Avery", "Jackson", "Ella", "Aiden",
                "Sofia", "Logan", "Grace", "Carter", "Aria",
                "Jayden", "Chloe", "David", "Luna", "Joseph",
                "Layla", "Samuel", "Mila", "Owen", "Zoe",
                "Gabriel", "Lily", "Wyatt", "Hannah", "John"
        };

        public Person() {
            Random rand = new Random();
            vorname = vornamen[rand.nextInt(vornamen.length)];
            auto = new Auto(); // Jede Person kriegt zufällig ein Auto
        }
        //FUNKTION
        public void ausgabe()
            {
                System.out.println("Person: " + vorname);
                auto.ausgabe(); // ZUGRIFF ZUM AUTO
                System.out.println("_________________");
        }

    }
