/*  Level 3

    Der Computer stellt dem User 5 Rechenaufgaben. Dazu werden zunächst die
    beiden Zahlen (jeweils zwischen 1 und 10) zufällig ermittelt. Im nächsten
    Schritt ermittelt der Computer zufällig, welche Rechenoperation benutzt werden soll.
    Zur Verfügung stehen:
        Addition (+)
        Subtraktion (-)
        Multiplikation (*)
        Division (/) (nur, wenn das Ergebnis ohne Nachkommastellen ist) Bsp.: 6/3 .. 8/2 .. etc..
        Modulo (%)

    Nach jeder Aufgabe erhält der User eine Information.
    Hat er richtig gerechnet, reicht ein "Prima" oder so :-)
    Hat er falsch gerechnet, wird ein "Leider falsch" zusammen mit der richtigen Lösung ausgegeben.

    Hat der User alle 5 Aufgaben bearbeitet, wird die Anzahl der korrekt bearbeiteten Aufgaben
    ausgegeben.
*/


import java.util.Random;
import java.util.Scanner;

public class Aufgabe5test
{
    public static void main(String[] args)
    {
        Random rand = new Random();
        Scanner scan = new Scanner(System.in);

        int rechenAufgabenZähler = 0;
        int richtigeAntworteZähler = 0;

        char[] rechenOperationen = {'+', '-', '*', '/', '%'};

        System.out.println("Kannst du noch Mathe? ");

        while (rechenAufgabenZähler < 5)
            {
            int zufallsZahl1 = rand.nextInt(1, 11);
            int zufallsZahl2 = rand.nextInt(1, 11);

            int index = rand.nextInt(rechenOperationen.length);
            char zufallsRechenOperation = rechenOperationen[index];
            int richtigeAntwort = 0;

            if (zufallsRechenOperation == '+')
                {
                richtigeAntwort = zufallsZahl1 + zufallsZahl2;
                }
            if (zufallsRechenOperation == '-')
                {
                richtigeAntwort = zufallsZahl1 - zufallsZahl2;
                }
            if (zufallsRechenOperation == '*')
                {
                richtigeAntwort = zufallsZahl1 * zufallsZahl2;
                }
            if (zufallsRechenOperation == '/')
                {
                while (zufallsZahl1 % zufallsZahl2 != 0)
                    {
                    zufallsZahl1 = rand.nextInt(1, 11);
                    zufallsZahl2 = rand.nextInt(1, 11);
                    }
                richtigeAntwort = zufallsZahl1 / zufallsZahl2;
                }

            if (zufallsRechenOperation == '%')
                {
                richtigeAntwort = zufallsZahl1 % zufallsZahl2;
                }

            System.out.print("Berechne das: " + zufallsZahl1 + " " + zufallsRechenOperation + " " + zufallsZahl2 + " = ");
            int eingabe = scan.nextInt();
            rechenAufgabenZähler++;

            if (eingabe == richtigeAntwort)
                {
                System.out.println("Richtig! ");
                richtigeAntworteZähler++;
                } else
                {
                System.out.println("Falsch! Richtig wäre: " + richtigeAntwort);

                }

            }
        System.out.println("Du hast " + richtigeAntworteZähler + " von 5 Aufgaben richtig gemacht!");
    }
}
