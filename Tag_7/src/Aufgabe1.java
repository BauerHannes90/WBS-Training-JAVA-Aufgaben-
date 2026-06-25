
/* Level 1

AUFGABE: Bibliotheksverwaltung
ZIEL:
Erstellen Sie ein Programm zur Verwaltung Ihrer Büchersammlung. Jedes Regal in der Bibliothek enthält eine Liste von Büchern.
In dieser Aufgabe sollen Sie ein Array verwenden, um die Titel der Bücher in einem Regal zu speichern und auszugeben.

ANFORDERUNGEN:
Erstellen Sie ein Java-Programm, das ein Array vom Typ String verwendet, um die Buchtitel in einem Regal zu speichern.
Definieren Sie ein Array regal mit einer festen Größe von 5, um die Buchtitel zu speichern.
Fügen Sie dem Array 5 Buchtitel hinzu. Jeder Buchtitel sollte ein String sein.
Verwenden Sie eine for-Schleife, um alle Buchtitel im Regal auszugeben. Nutzen Sie die length-Eigenschaft des Arrays für die Schleifenbedingung.

*/

public class Aufgabe1
{
    public static void main(String[] args)
    {
        String[] Bücher = new String[5];
        Bücher[0] = "The Art of Disassembly";
        Bücher[1] = "Computer Architecture";
        Bücher[2] = "The Subtle Art of Not Giving a F*ck";
        Bücher[3] = "Atomic Habits";
        Bücher[4] = "Liebe in den Zeiten des Hasses";

        for(int i = 0; i < Bücher.length; i++) {
        System.out.println(Bücher[i]);

        }
    }
}
