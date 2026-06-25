
/*  Level 1

    Das Programm ermittelt die kleinste und größte Zahl, die der User eingegeben hat.

    Dazu teilt er dem Programm vorher die gewünschte Anzahl an Zahlen mit, die eingegeben werden.
    Danach gibt der User die Zahlen ein.
    Am Ende gibt das Programm die größte und kleinste dieser Zahlen aus.

    Erstellen Sie zuerst den Pseudocode und anschließend den passenden Java Code.
*/
import java.util.Scanner;

public class Aufgabe3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Wie viele Zahlen möchtest du eingeben? ");
        int wieVielMal = scanner.nextInt();


        System.out.print("Gib eine Zahl ein: ");
        int zahl = scanner.nextInt();

        int kleinsteZahl = zahl;
        int groessteZahl = zahl;

        // Schleife startet ab 1, weil die 1. Zahl schon gelesen wurde

        for (int i = 1; i < wieVielMal; i++) {
            System.out.print("Gib eine Zahl ein: ");
            zahl = scanner.nextInt();

            if (zahl < kleinsteZahl) {
                kleinsteZahl = zahl;
            }

            if (zahl > groessteZahl) {
                groessteZahl = zahl;
            }
        }

        System.out.println("Kleinste Zahl: " + kleinsteZahl);
        System.out.println("Größte Zahl: " + groessteZahl);

        scanner.close();
    }
}










/*
import java.util.Scanner;

public class Aufgabe3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("Wie viele Zahlen möchtest du eingeben? ");
        int n = scanner.nextInt();


        int kleinsteZahl = Integer.MAX_VALUE;
        int groessteZahl = Integer.MIN_VALUE;


        for (int i = 0; i < n; i++) {
            System.out.print("Gib eine Zahl ein: ");
            int zahl = scanner.nextInt();


            if (zahl < kleinsteZahl) {
                kleinsteZahl = zahl;
            }


            if (zahl > groessteZahl) {
                groessteZahl = zahl;
            }
        }

        System.out.println("Kleinste Zahl: " + kleinsteZahl);
        System.out.println("Größte Zahl: " + groessteZahl);

        scanner.close();
    }
}

 */