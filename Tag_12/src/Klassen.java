/*
    Einstieg in die Objekt-Orientierte-Programmierung (OOP):

    Objektorientierte Programmierung wird gerne als Philosophie bezeichnet.
    Die OOP beschreibt, wie wir Programme aufbauen, bzw. strukturieren.
    Die OOP ist also vor allem ein "Ordnungsprinzip"

    Klassen sind ein zentrales Konzept in der objektorientierten Programmierung, da sie es ermöglichen, Code in logische Module zu
    unterteilen, die unabhängig entwickelt, getestet und gewartet werden können, und einmal geschriebene Klassen in verschiedenen
    Teilen eines Programms oder in verschiedenen Projekten wiederverwendet werden können.

    Die Literatur (bzw. gerne auch IHK-Prüfer) spricht von (bzw. fragt nach) den sogenannten "Säulen der OOP":
    - Die erste Säule ist die "Abkapselung" (oder auch "Kapselung", Englisch: Encapsulation).
      Damit ist eine Form der Modularisierung gemeint. Wir kapseln Klassen und Objekte voneinander ab, um sie möglichst unabhängig
      voneinander zu machen.
      Kapselung beschreibt auch das Verhindern von Zugriff auf Teile des Codes durch andere Teile. Attribute werden privat und den
      Zugriff darauf regeln Methoden.
    - Die Vererbung ist die zweite Säule (Englisch: Inheritance).
      Dadurch können Klassen generalisiert oder spezialisiert werden. Eine neue Klasse erbt von einer alten → Code kann übernommen
      und wiederverwendet werden.
    - Die dritte Säule ist die Polymorphie ("Vielgestaltigkeit", Englisch: Polymorphism)
        Methoden mit demselben Namen können unterschiedliches Verhalten haben.
        - Statische Polymorphie: Methodenüberladung
        - Dynamische Polymorphie: Methodenüberschreibung

*/

import java.time.LocalDate;
import java.util.Random;
import java.util.Scanner;

public class Klassen
    {
        public static void main(String[] args)
            {
                // Jede Klasse stellt auch immer einen Datentyp dar.
                // Mit diesem Datentyp können wir Variablen erstellen
                // aber auch Arrays erzeugen.

                // 1. Objekt der Klasse Person erzeugt
                // Instanziierung (Instanz = Objekt) -> Es wird ein Objekt erschaffen.
                Person max = new Person(); // Erzeugung eines Objektes der Klasse Person

                // Attribute mit Werten befüllt bzw. Methoden der Klasse Person aufgerufen
                // max.id = 1; // da id private gesetzt ist, kann das Attribut nicht direkt befüllt werden
                // nur über den Umweg der setId-Methode
                max.setId(1);
                System.out.println("Die Id ist: " + max.getID());

                // max.name = "Max Mustermann"; //mit private Zugriff geschützt
                max.setName("Max Mustermann");
                System.out.println("Der Name ist: " + max.getName());

                // max.geburtsdatum = LocalDate.of(1978,5,8); // mit dem Keyword 'private' haben wir den direkten Zugriff verhindert
                max.setGeburtsdatum(LocalDate.of(1978,5,8));
                System.out.println("Das Geburtsdatum ist: " + max.getGeburtsdatum());

                max.sprechen("Ich bin toll.");
                max.tanzen();
                max.laufen();

                System.out.println("**************************************************************************************************");
                System.out.println("*** Neues Objekt der Klasse Person ***************************************************************");
                System.out.println("**************************************************************************************************");
                // 2. Objekt der Klasse Person anlegen
                Person peter = new Person();
                //peter.name = "Peter Parker";
                //peter.geburtsdatum = LocalDate.of(1985,2,8);
                //peter.id = 2;

                peter.setName("Peter Parker");
                peter.setId(2);
                peter.setGeburtsdatum(LocalDate.of(1985,2,8));

                System.out.println("Infos zur 2. Person: ");
                System.out.println(peter.getName());
                System.out.println(peter.getID());
                System.out.println(peter.getGeburtsdatum());

                peter.tanzen();
                peter.laufen();
                peter.sprechen("Ich bin Spider Man.");



            }
    }
