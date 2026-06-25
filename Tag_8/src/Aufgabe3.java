/*  Level 1

	Das Programm fragt zu Beginn einmalig zwei ganze Zahlen ab, die für die Breite und Länge eines Rechteckes stehen.

	Anschließend startet eine Schleife, in der pro Durchlauf das Produkt der beiden Zahlen (also die Fläche des Rechteckes) abgefragt wird. Die Schleife wird so lange wiederholt,
	solange die Eingabe nicht der Fläche entspricht.

	Nach der Schleife wird ausgegeben, wie viele Versuche der User benötigte, bis er die korrekte Fläche eingab.

	Pseudocode und lauffähiges JAVA Programm sind zu erstellen.
*/


import java.util.Scanner;

public class Aufgabe3
{
    public static void main(String[] args)
    {
        double breite;
        double länge;
        double eingabe;
        int versuch = 0;

        Scanner scan = new Scanner(System.in);

        System.out.println("Breite eingeben: ");
        breite = scan.nextDouble();

        System.out.println("Länge eingeben: ");
        länge = scan.nextDouble();

        double fläche = breite * länge;

        do {
        System.out.println("Kannst du Mathe? Berechne die Fläche des Rechteckes und gib hier einfach ein:  ");
        eingabe = scan.nextDouble();
        versuch ++;
        System.out.println("Das ist dein " + versuch + ". Versuch.");
        } while(fläche != eingabe);

        System.out.println("Gute Arbeit! Richtig berechnet! ");

        scan.close();


    }
}
