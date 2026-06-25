import java.util.Random;

public class Sammlung
    {
        static void begruessungAufItalienisch()
            {
                System.out.println("Buongiorno insieme.");
            }

        static void begruessungAufChinesisch()
            {
                System.out.println("zǎo shàng hǎo!");
            }

        static void würfel()
            {
                Random rand = new Random();
                int zahl = rand.nextInt(1,7); //1-6
                System.out.println(zahl);
            }
    }
