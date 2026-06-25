
/* Level 1
 * Sie möchten Ihre Musiksammlung verwalten.
 * Erstellen Sie ein Array "Album" vom Typ String mit der Größe 5 (Es ist ein kleines Album).
 * Geben Sie 5 Songtitel per Konsole ein und speichern Sie diese im Array.
 * In einer For-Schleife sollen dann alle Songs des Albums ausgegeben werden. Verwenden Sie Length-Eigenschaft des Arrays für die Schleifenbedingung.
 */

import java.util.Scanner;

public class Aufgabe0
{
    public static void main(String[] args)
    {


        String[] Album = new String[5];


        Scanner scan = new Scanner(System.in);
        System.out.print("Gebe den ersten Song ein: ");
        Album[0] = scan.nextLine();


        System.out.print("Gebe den zweiten Song ein: ");
        Album[1] = scan.nextLine();


        System.out.print("Gebe den dritten Song ein: ");
        Album[2] = scan.nextLine();


        System.out.print("Gebe den vierten Song ein: ");
        Album[3] = scan.nextLine();


        System.out.print("Gebe den fünften Song ein: ");
        Album[4] = scan.nextLine();

        for (int i = 0; i < Album.length; i++) {
        System.out.println(Album[i]);

        }
        scan.close();

    }
}
