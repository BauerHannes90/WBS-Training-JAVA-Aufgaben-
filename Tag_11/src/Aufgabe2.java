
/*  Level 1

    Der User gibt in der Main einen freundlichen Begrüßungstext ein.
    Dieser Text wird an die Methode "ausgabe()" übergeben und ausgegeben.
*/

import java.util.Scanner;

public class Aufgabe2
    {
        public static void main(String[] args)
            {
                Scanner scan = new Scanner(System.in);
                System.out.print("Begrüße mich bitte ganz herzlich! ");
                String eingabe = scan.nextLine();

                begruessung(eingabe);

                scan.close();
            }
        static void begruessung(String text){
            System.out.printf("Du hast mich mit '%s' gegrüßt! ",text);
        }
    }
