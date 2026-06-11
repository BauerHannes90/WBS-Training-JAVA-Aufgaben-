
/*  Level 1
    Gegeben ist folgender Pseudocode:

    Beginn
    {
        alter = Eingabe

        wenn (alter >= 18)
        {
            Ausgabe: "In Deutschland gelten Sie als volljährig."
        }
        sonst
        {
            Ausgabe: "In Deutschland gelten Sie noch nicht als volljährig."
        }
    }

    Setzen Sie dieses Programm in Java um.
*/


import java.util.Scanner;

public class Aufgabe1
{
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Wie alt bist du denn? ");
        int alter = scan.nextInt();


        if (alter >= 18) {
    System.out.println("In Deutschland gelten Sie als volljährig.");
    }
        else {
    System.out.println("In Deutschland gelten Sie noch nicht als volljährig");
    }
        scan.close();
    }
}
