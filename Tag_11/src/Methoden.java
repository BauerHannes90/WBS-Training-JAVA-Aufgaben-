/*
    In Java spielen Methoden eine zentrale Rolle. Sie bestimmen das Verhalten von Objekten und somit
    auch das Verhalten des gesamten Programms. Methoden sind Teile von Programmcode, die durch den
    Aufruf immer wieder verwendet werden können.

	Hinweis zu den Begriffen:
	"Funktion" und "Methode" sind in Java Synonyme. Gelegentlich wird der Begriff "Funktion"
	für statische Methoden verwendet. Java kennt auch das Konzept der "anonymen Funktion",
	die aber nicht Bestandteil dieses Themenfeldes ist (FIAEler können sich auf OP2 freuen).
	Gelegentlich findet man auch den Begriff "Operation".
 */

import java.util.Random;
import java.util.Scanner;

public class Methoden
    {
        // 1. Methode
        // Statische Methode
        static void begruessung()
            {
                System.out.println("Hallo zusammen!");
            }

        // 2. Methode
        // Nicht-Statischen Methode
        void begruessungAufEnglisch()
            {
                System.out.println("Hello!");
            }

        // 3. Methode
        // Methode MIT Übergabeparameter(Input)
        static void meinLiebling(String b)
            {
                for(int i = 0; i<10; i++)
                    {
                        System.out.println(b);
                    }
            }

        // 4. Methode
        // Methode MIT zwei Übergabeparametern
        // Anzahl und Name
        static void xMalNameSagen(String name, int anzahl)
            {
                for(int i = 0; i<anzahl; i++)
                    {
                        System.out.println(name);
                    }
            }

        // 5. Methode
        // Methode MIT Rückgabewert
        // statt void wird nun der DATENTYP in den Methodenkopf hinzugefügt, der return/zurückgegeben wird
        static int würfeln()
            {
                Random rand = new Random();
                int zahl = rand.nextInt(1,7); // zufällige Zahl zwischen 1 und 6
                return zahl;
            }

        public static void main(String[] args)
            {
                // Integer ist der Klassenname und in dieser Klasse finden wir die Methode parseInt
                // die Methode parseInt wandelt einen übergebenen String zu einem int um
                // Bei STATISCHE METHODEN können wir direkt die Methode über den Klassennamen erreichen
                Integer.parseInt("1");

                // Random ist der Klassenname und nextInt() ist die Methode
                // bei NICHT-STATISCHE METHODEN müssen wir zuerst ein Objekt erzeugen
                // und dann über den Objektnamen können wir die Methode aufrufen
                Random rand = new Random(); //Erzeugung eines Objektes
                rand.nextInt(); // Aufruf der Methode über den Objbektnamen

                System.out.println("\n*****************************************************");
                System.out.println("*** Methodenaufruf STATISCHE Methode **********");
                System.out.println("*****************************************************");

                System.out.println("Gleich wird eine Funktion aufgerufen:");

                //Methodenaufruf Methode 1
                begruessung(); //Funktionsaufruf in der selben Klasse

                System.out.println("Nun sind wir wieder im Hauptprogramm.");

                System.out.println("\n*****************************************************");
                System.out.println("*** Methodenaufruf aus anderer Klasse ***************");
                System.out.println("*****************************************************");

                Sammlung.begruessungAufItalienisch(); //Funktionsaufruf aus einer anderen Klasse 'Sammlung'
                Sammlung.begruessungAufChinesisch();  //Funktionsaufruf aus einer anderen Klasse 'Sammlung'
                Sammlung.würfel();                    //Funktionsaufruf aus einer anderen Klasse 'Sammlung'
                Sammlung.würfel();                    //Funktionsaufruf aus einer anderen Klasse 'Sammlung'


                System.out.println("\n*****************************************************");
                System.out.println("*** Methodenaufruf NICHT-STATISCHE Methode **********");
                System.out.println("*****************************************************");
                // NICHT-STATISCHE Methode
                //Methodenaufruf Methode 2
                Methoden m = new Methoden(); // Objekt der Klasse erzeugen
                m.begruessungAufEnglisch();  // Aufruf der Methode über den Objektnamen


                System.out.println("\n*****************************************************");
                System.out.println("*** Methodenaufruf mit Übergabeparameter ************");
                System.out.println("*****************************************************");

                Scanner scan = new Scanner(System.in);
                System.out.println("Wie soll dein Liebling angesprochen werden?");
                String b = scan.nextLine();

                //Methodenaufruf Methode 3
                // Methodenaufruf mit einem Übergabeparameter
                // dh. in der runden Klammer wird ein Wert mitgeliefert
                meinLiebling(b);

                System.out.println("Feierabend!");


                System.out.println("\n*****************************************************");
                System.out.println("*** Methodenaufruf mit 2 Übergabeparameter **********");
                System.out.println("*****************************************************");

                System.out.println("Wie soll dein Liebling angesprochen werden?");
                String name = scan.nextLine();

                System.out.println("Wie oft möchtest du ihn/sie rufen?");
                int anzahl = Integer.parseInt(scan.nextLine());

                //Methodenaufruf Methode 4
                xMalNameSagen(name,anzahl);

                System.out.println("Jetzt ist aber genug!");

                System.out.println("\n****************************************************");
                System.out.println("*** Methodenaufruf mit Rückgabewert ******************");
                System.out.println("******************************************************");

                System.out.println("Es wird gewürfelt und die zwei Würfelzahlen werden addiert. ");
                //Methodenaufruf Methode 5
                int zahl1 = würfeln();  // Der Rückgabewert der Methode MUSS in einer Variablen gespeichert werden
                // um damit zu arbeiten, ansonsten verpufft das Ergebnis
                int zahl2 = würfeln();
                int sum = zahl1+zahl2;

                System.out.println("Würfelzahl 1 : " + zahl1);
                System.out.println("Würfelzahl 2: " + zahl2);
                System.out.println("Du hast insgesamt " + sum + " gewürfelt.");

                //Direkte Ausgabe der gewürfelten Zahl
                System.out.println("\nNochmal gewürftelt, deine Zahl ist: " + würfeln());

            }

    }
