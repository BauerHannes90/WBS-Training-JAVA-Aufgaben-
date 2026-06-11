
/* Level 2
    Eine Gruppe von Personen plant einen gemeinsamen Kinobesuch.

    Das zu erstellende Programm soll die Gesamtkosten ermitteln und fragt zu diesem Zweck
    ⦁	den Einzelpreis pro Ticket und
    ⦁	die Anzahl der zu dieser Gruppe gehörenden Personen ab.

    Außerdem soll berücksichtigt werden, dass bei einer Gruppe von mehr als 4 Personen ein Rabatt von 10% gewährt wird.

    Erstellen Sie zuerst den Pseudocode und anschließend den passenden Java Code.
*/

import java.util.Scanner;

public class Aufgabe2
{
    public static void main(String[] args)
    {
        double einzelPreis;
        int gruppenGroesse;
        double gesamtSumme = 0;

        Scanner scan = new Scanner(System.in);


        System.out.print("Wie hoch ist der Einzelpreis? ");
        einzelPreis = Double.parseDouble(scan.nextLine());

        System.out.print("Wie viele Personen sind da? ");
        gruppenGroesse = scan.nextInt();


        if(gruppenGroesse > 4) {
        System.out.println((gesamtSumme + einzelPreis * gruppenGroesse) * 0.9 + " Euro");
        }
        else {
        System.out.println(gesamtSumme + einzelPreis * gruppenGroesse + " Euro");

        }


        scan.close();



    }
}
