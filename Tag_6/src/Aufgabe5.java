
/*  Level 2
    Das Programm soll eine Zufallszahl zwischen 1 und inklusive 99 ermitteln.
    Der User darf 10 Mal versuchen, die Zahl zu erraten.
    Wenn der User die Zahl nicht getroffen hat, gibt das Programm aus, ob die Zufallszahl größer oder kleiner ist.
    Schafft es der User in 10 oder weniger Versuchen, hat er oder sie gewonnen.
    Sonst hat er oder sie verloren.

    Erstellen Sie zuerst den Pseudocode und anschließend den passenden Java Code.
*/

import java.util.Random;
import java.util.Scanner;

public class Aufgabe5 {
    public static void main(String[] args) {

        int zufallszahl;
        int versuch = 10;
        int eingabe;
        boolean gewonnen = false;

        Random random = new Random();
        zufallszahl = random.nextInt(100);
        Scanner scan = new Scanner(System.in);
        System.out.println("Wir spielen jetzt ein Spiel. Errate eine Zahl zwischen 1 und 99. Du hast 10 Versuche.");


        for (versuch = 10; versuch > 0; versuch--) {
            System.out.println("Deine Eingabe: ");
            eingabe = scan.nextInt();


        if (eingabe == zufallszahl){
            System.out.println("Richtig! Du hast gewonnen!");
            gewonnen = true;
            break;
        }
        else if (eingabe < zufallszahl){
            System.out.println("Größer.");
            }
        else {
            System.out.println("Kleiner.");
        }
            System.out.println("Du hast noch " + versuch + " Versuche");
        }

        if (!gewonnen) {
            System.out.println("Du hast verloren! die Zahl war: " + zufallszahl);
        }


        scan.close();
    }
}
