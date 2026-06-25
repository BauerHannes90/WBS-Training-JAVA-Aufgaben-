import java.util.Scanner;

public class Aufgabe2 {
    public static void main(String[] args) {

        double länge;
        double breite;
        int räumeAnzahl;
        double fläche = 0;

        Scanner scan = new Scanner(System.in);

        System.out.print("Wie viele Räume gibt es? ");
        räumeAnzahl = scan.nextInt();


/*
        if (!scan.hasNextInt()) {
            System.out.println("Die Anzahl der Räume muss eine ganze Zahl sein!");
            return;
        }




        if (räumeAnzahl <= 0) {
            System.out.println("Die Anzahl muss größer als 0 sein!");
            return;
        }

 */

        for (int i = 0; i < räumeAnzahl; i++) {
            System.out.print("Länge eingeben: ");
            länge = scan.nextDouble();

            System.out.print("Breite eingeben: ");
            breite = scan.nextDouble();

            fläche += länge * breite;
        }

        System.out.println("Gesamtfläche: " + fläche);

        scan.close();
    }
}
