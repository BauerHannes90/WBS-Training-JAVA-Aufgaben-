/* Level 1
Zeichnen Sie bitte eine UML-Notation für die folgende Klasse:
- Name: Fußballfeld
- Member:
  3 private Attribute:
    breite (Integer)
    länge (Integer)
    dfbTauglich (Boolean)
  1 public Methode:
    Name: zeigeAlle
    Übergabewerte: Keine
    Funktion: Gibt die Werte der drei Attribute auf der Konsole aus
    Rückgabewert: Keiner
  1 Konstruktor:
    Name: Fußballfeld
    Übergabewerte: Länge und Breite des Fußballfeldes
    Funktion: - initialisiert die Attribute "breite" und "länge" mit den Übergabewerten
              - setzt dfbTauglich auf True, falls 45<=breite<=55 UND 90<=länge<=110, sonst dfbTauglich=False
    Rückgabewert: Keiner

Schreiben Sie bitte in Programm, in dem ...
- die Klasse 'Fußballfeld' implementiert wird
- im Main die Funktionalität der Klasse getestet wird


        -----------------------------
        |        Fußballfeld       |
        -----------------------------
        | - breite: int            |
        | - länge: int             |
        | - dfbTauglich: boolean   |
        -----------------------------
        | + Fußballfeld(länge:int,
        breite:int)                |
        | + zeigeAlle(): void      |
        -----------------------------
*/

public class Aufgabe2
    {
        public static void main(String[] args)
            {
                Fußballfeld feld1 = new Fußballfeld(91, 54);
                feld1.zeigeAlle();

                System.out.println("----------------");

                Fußballfeld feld2 = new Fußballfeld(40,110);
                feld2.zeigeAlle();
            }

    }
