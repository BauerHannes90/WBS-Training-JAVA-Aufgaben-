
/*  Level 1

	Der User gibt zunächst das Startkapital ein.
	Anschließend gibt er das Zielkapital ein.
	Zuletzt gibt er den Zinssatz ein.

	Das Programm berechnet nun, wie viele Jahre benötigt werden,
	um das Zielkapital zu erreichen.

	Pseudocode und lauffähiges Programm in JAVA sind zu erstellen.
*/

import java.util.Scanner;

public class Aufgabe2
{
    public static void main(String[] args)
    {
        double startkapital;
        double zielkapital;
        double zinssatz;


        Scanner scan = new Scanner(System.in);
        System.out.println("Startkapital eingeben (in Euro): ");
        startkapital = scan.nextDouble();


        System.out.println("Zielkapital eingeben (in Euro): ");
        zielkapital = scan.nextDouble();

        System.out.println("Zinssatz eingeben (in %): ");
        zinssatz = scan.nextDouble();

        int jahre = 0;

        while (startkapital < zielkapital) {

        startkapital = startkapital + startkapital * zinssatz / 100;
        jahre++;

    }



        System.out.printf("Das Zielkapital wird in %d Jahren erreicht",jahre);



        scan.close();

    }
}
