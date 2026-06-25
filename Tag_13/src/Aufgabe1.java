
/* Level 1
 * Erstellen Sie die Klasse "Song" mit den Attributen
 * string "titel", int "dauerSekunden", string "interpret"
 * passenden Getter und Setter für die Attribute
 * und der Methode "spielen", die auf der Konsole alle Informationen über den Song ausgibt (die Dauer dabei in Minuten und Sekunden, z.B. 03:35).
 *
 * Über einen Konstruktor sollen die Attribute initialisiert werden.
 *
 * Erstellen Sie in der Main einen Song und rufen Sie die Methode auf.
 */

public class Aufgabe1
    {
        public static void main(String[] args)
            {
                Song song1 = new Song("Lose Yourself", 326, "Eminem");

                song1.spielen();

            }

    }
