
/*  Level 1

Ein User soll ein Passowort eintippen und immer wieder eine Rückmeldung bekommen
falls das Passwort ungültig ist.
_____________________________________________________________________
Ein Passwort ist gültig, wenn:

Es mindestens 8 Zeichen lang ist.
Es mindestens eine Ziffer enthält.
_____________________________________________________________________
Gib aus:

„Passwort gültig“
„Zu kurz“
„Keine Zahl enthalten“

Verwende verschachtelte Bedingungen.

*/

import java.util.Scanner;

public class Aufgabe4
    {
        public static void main(String[] args)
            {

                String passwort;



                Scanner scan = new Scanner(System.in);

                System.out.println("Bitte Passwort eintippen: ");
                passwort = scan.nextLine();

                if (passwort.length() >= 8){
                    for(char i:passwort.toCharArray()){
                        if (Character.isDigit(i)){
                            System.out.println("Passwort ist gültig");
                        }
                        else {
                            System.out.println("Passwort muss eine Ziffer enthalten");
                        }
                    }
                }
                else {

                    System.out.println("Passwort ist zu kurz");

                }
            }



    }
