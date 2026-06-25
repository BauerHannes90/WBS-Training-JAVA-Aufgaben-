import java.util.Scanner;

public class BonusAufgabe2OHNEvoidMITreturn
    {
        static int zahl1;
        static int zahl2;
        static int ergebnis;

        static Scanner scan = new Scanner(System.in);

        public static void main(String[] args)
            {
                System.out.println("Bitte die erste Zahl eingeben: ");
                zahl1 = scan.nextInt();
                System.out.println("Bitte die zweite Zahl eingeben: ");
                zahl2 = scan.nextInt();

                ergebnis = addiere(zahl1, zahl2);
                System.out.printf("Die Summe ist: %d",ergebnis);

            }

        static int addiere(int a, int b){
            return a+b;
        }
    }
