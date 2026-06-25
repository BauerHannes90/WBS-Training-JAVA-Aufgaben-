import java.util.Arrays;

public class Array
{
    /*
    Arrays sind Datenstrukturen, die es uns ermöglichen, mehrere Werte desselben Typs unter einem einzigen Namen zu speichern.

    Arrays helfen uns, Daten organisiert zu halten. Anstatt viele einzelne Variablen zu deklarieren, kann ein Array verwendet werden, um verwandte
    Daten zusammenzufassen.
    Wir können auf jedes Element in einem Array über dessen Index zugreifen. Dies macht es einfach, Daten zu lesen und zu ändern.

    Arrays sind speichereffizient, da sie in einem zusammenhängenden Speicherblock gespeichert werden. Dies kann die Leistung verbessern,
    insbesondere bei großen Datenmengen.

    Wir können leicht über Arrays iterieren, um alle Elemente zu verarbeiten, z.B. mit einer For-Schleife.

    Hinweis: Arrays werden im Deutschen häufig als "Felder" bezeichnet. Der Begriff "Feld", "Field" im Englischen, wird aber auch für Instanz-Variablen
    verwendet und kann daher zur Verwechslung führen.
 */

    public static void main(String[] args)
    {

        // Bisher eine Variable pro Wert
        int zahl1 = 5;
        int zahl2 = 10;
        zahl1 = 15;

        System.out.println(zahl1);
        System.out.println(zahl2);

        System.out.println("\n*********************************************");
        System.out.println("Arrays Allgemein");
        System.out.println("*********************************************");

        // Programmiernoten (5 Bausteine)
        // ich möchte 5 Integer-Werte in einer Variablen speichern

        // Deklaration und Definition von Arrays (und mit 'new': erzeugen eines Objektes vom angegebenen Typ)
        // mit den eckigen Klammern am Datentyp legen wir fest, dass es sich hier um ein Array handelt.
        int[] programmiernoten = new int[5]; // Die 5 gibt an, dass dieses Array 5 Elemente speichern kann

        // Auf die einzelnen Positionen eines Arrays kann über dessen Index zugegriffen werden. Syntax: arrayName[index]
        // Wichtig: in Java (und den meisten Programmiersprachen) wird beim Index mit 0 beginnend gezählt.
        // Ein Array mit 5 Stellen hat also die Index-Positionen 0,1,2,3,4
        programmiernoten[0] = 70;
        programmiernoten[1] = 80;
        programmiernoten[2] = 100;
        programmiernoten[3] = 85;
        programmiernoten[4] = 55;
        //  programmiernoten[5] = 77; // Programmabsturz! ArryIndexOutOfBoundsException -> Anzahl = 5: da wir mit 0 beginnen, geht es nur bis 4!


        // Sofortige Initialisierung und Deklarierung
        // Sind die Werte des Arrays schon bei der Deklaration bekannt, können sie bei der Instanziierung des Arrays bereits angegeben werden.
        int[] intArray = new int[] {1,2,3,4,5,6,7};
        int[] intArray2 = {11, 2, 333, 4, 55}; // das new int[] kann bei dieser Schreibweise weggelassen werden


        System.out.println("\nKontrollausgabe der Arrays");
        System.out.println("*** Ausgaben von 'programmiernoten'-Array ***");
        System.out.println("Die zweite Programmiernote war: " + programmiernoten[1]); //Einzelne Werte ausgeben
        System.out.println("Die fünfte Programmiernote war: " + programmiernoten[4]);


        for(int i = 0; i<5; i++)
            {
            System.out.println("Deine " + (i+1) +". Programmiernote ist: " + programmiernoten[i]);
            }

        System.out.println("*********************************************");
        System.out.println("\n*** Ausgaben von intArray ***");
        // Zahl 4 im intArray soll ausgegeben werden
        System.out.println(intArray[3]);
        System.out.println("mit Schleife:");

        // Als Endebedingung der Schleife kann i<7 oder eben mit der Methode i<intArray.length genutzt werden
        for(int i = 0; i< intArray.length; i++)
            {
            System.out.println(intArray[i]);
            }

        System.out.println("Um die Größe des Arrays herauszufinden kann man die Methode 'NameDesArrays.length' nutzen'");
        System.out.println("Größe von intArray: " + intArray.length);


        System.out.println("*********************************************");
        System.out.println("\n*** Ausgaben von intArray2 ***");
        for(int i = 0; i< intArray2.length; i++)
            {
            System.out.println(intArray2[i]);
            }

        System.out.println("*********************************************");
        // Das Array ohne Schleife ausgeben:
        // Für schnelle und einfach Ausgabe von Arrys können wir Arrays.toString() verwenden
        System.out.println("\n*** Ausgabe mit toString ***");
        System.out.println(Arrays.toString(programmiernoten));

        System.out.println("*********************************************");
        // Das ganze geht natürlich auch für andere Datentypen:
        System.out.println("\n*** Neues Array Datentyp Double ***");

        double[] temperatur = new double[] {30, 25, 17.5, 22.2, 35, 28};
        System.out.println("Kontrollausgabe aller Temperaturen: " + Arrays.toString(temperatur));

        // Ändern einer Temperatur an Tag 2 soll korrigiert werden auf 32.5 Grad
        temperatur[1] = 32.5;
        System.out.println("Kontrollausgabe aller Temperaturen: " + Arrays.toString(temperatur));

        System.out.println("*********************************************");
        System.out.println("\n*** Neues Array Datentyp String ***");
        String[] namensliste = new String[] {"Semir", "Lars", "Nico", "Andreas"};
        System.out.println("Namensliste: " + Arrays.toString(namensliste));

        System.out.println("\n*** Array über Schleife mit Werten füllen ***");
        int[] zahlenArray = new int[10];

        // Befüllen über eine Schleife
        for(int i = 0; i<10; i++)
            {
            zahlenArray[i] = (i+1)*2;
            }

        System.out.println(Arrays.toString(zahlenArray));

        for(int i = 0; i<10; i++)
            {
            zahlenArray[i] = (i+1)*3;
            }

        System.out.println(Arrays.toString(zahlenArray));

        System.out.println("**************************************");
        System.out.println("\n*** Array mit Buchstaben befüllen ***");
        char[] buchstaben = new char[26]; //char-Array mit Platz für 26 Zeichen/Buchstaben wird angelegt

        // Ich habe zwei Zähler verwendet und beide pro Schleifendurchlauf erhöht
        int i = 0;
        for(char buchstabe = 'A'; buchstabe <= 'Z'; buchstabe++, i++)
            {
            buchstaben[i] = buchstabe;
            }

        System.out.println(Arrays.toString(buchstaben));

        System.out.println("**************************************");
        System.out.println("\n *** Arrays sortieren ***");
        // ich möchte das Temperaturen-Arry sortieren
        System.out.println(Arrays.toString(temperatur));
        Arrays.sort(temperatur);
        System.out.println(Arrays.toString(temperatur));











    }
}
