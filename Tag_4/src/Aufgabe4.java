
/* Level 1

    Das Programm soll aus zwei eingegebenen Zahlen den größeren der beiden ermitteln.

    Es soll der Text "Geben Sie bitte die erste Zahl ein" auf der Konsole ausgegeben werden.
    Daraufhin gibt der User eine ganze Zahl ein.
    Dann wird "Geben Sie bitte die zweite Zahl ein" ausgegeben und der User gibt die zweite Zahl ein.
    Zum Schluss wird die größere der beiden Zahlen mit dem Text "Das Maximum aus ... und ... ist ..." ausgegeben.

    Erstellen Sie zuerst den Pseudocode und setzen Sie das Programm anschließend in Java um.
*/


import java.util.Scanner;

public class Aufgabe4
{
    public static void main(String[] args)
    {
        int zahl1;
        int zahl2;

        Scanner scan = new Scanner(System.in);

        System.out.print("Geben Sie bitte die erste ganze Zahl ein: ");
        zahl1 = Integer.parseInt(scan.nextLine());

        System.out.print("Geben Sie bitte die zweite ganze Zahl ein: ");
        zahl2 = Integer.parseInt(scan.nextLine());

        if (zahl1 > zahl2){
        System.out.printf("Das Maximum aus %d und %d ist %d", zahl1, zahl2, zahl1);
        }
        else if(zahl2 > zahl1){
        System.out.printf("Das Maximum aus %d und %d ist %d", zahl1, zahl2, zahl2);
        }
        else{
            System.out.println("Die Zahlen sind gleich");
            }



        scan.close();





    }
}
