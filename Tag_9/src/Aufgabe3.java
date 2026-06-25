
/*  Level 1

Eine Integer-Variable 'Punktzahl' soll mit einer Randomzahl zwischen 1 und 100 gefüllt werden.

Gebe zur Zahl den passenden String aus: zb. "Sehr gut"

Verwende verschachtelte if-Anweisungen.
____________________________________________________

90–100 → Sehr gut
80–89 → Gut
67–79 → Befriedigend
50–66 → Ausreichend
0–49 → Nicht bestanden
____________________________________________________




*/


import java.util.Random;

public class Aufgabe3
    {
        public static void main(String[] args)
            {
                Random rand = new Random();

                int punktzahl = rand.nextInt(1, 101);
                String note = "";

                if (punktzahl >= 90){
                    note = "Sehr Gut";
                }
                else if (punktzahl >= 80){
                    note = "Gut";
                }
                else if (punktzahl >= 67){
                    note = "Befriedigend";
                }
                else if (punktzahl >= 50){
                    note = "Ausreichend";
                }
                else if (punktzahl >= 0){
                    note = "Nicht bestanden";
                }

                System.out.printf(punktzahl + " entspricht der Note " + note);
            }
    }
