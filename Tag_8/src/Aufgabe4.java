
/*  Level 1
    Gegeben ist folgender Pseudocode um eine Quersumme zu berechnen:

    Beginn
        zahl: int = Eingabe
        summe: int = 0

        Solange zahl > 0
             summe = summe + zahl % 10
             zahl = zahl / 10
        Ende Solange

        Ausgabe: summe

    Ende

    Setzen Sie den vorgegebenen Programmcode in Java um.
*/

import java.util.Scanner;

public class Aufgabe4
{
    public static void main(String[] args)
    {
        int eingabe;
        int summe = 0;


        Scanner scan = new Scanner(System.in);

        System.out.println("Eine Zahl eingeben: ");

        eingabe = scan.nextInt();
        int zahl = eingabe;



        while (zahl > 0) {
        summe = summe + zahl % 10;
        zahl = zahl / 10;
        }

        System.out.println(summe);

        scan.close();


    }

}
