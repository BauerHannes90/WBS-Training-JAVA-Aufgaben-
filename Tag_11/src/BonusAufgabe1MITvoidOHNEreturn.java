import java.util.Scanner;

public class BonusAufgabe1MITvoidOHNEreturn
    {
        static String name;
        static int mal;
        static Scanner scan = new Scanner(System.in);

        public static void main(String[] args)
            {


                System.out.print("Wie ist dein Name? ");
                name = scan.nextLine();
                System.out.print("Wie viel mal soll ich 'Hallo' sagen? ");
                mal = scan.nextInt();
                sagHalloXMal(name, mal);

            }
        static void sagHalloXMal(String name, int mal)
            {

            for (int i = 0; i < mal; i++ )
            {
                System.out.println("Hallo " + name);
            }
            }
    }

