


import java.util.Arrays;

public class ForEach_Verzweigungen
    {

        public static void main(String[] args)
            {
                System.out.println("************************************************");
                System.out.println("***** ForEach-Schleife *************************");
                System.out.println("************************************************");
                // Ein Array zur Aufnahme von Zahlen
                int[] intArray = new int[10];

                // Befüllen des Arrays mit 10 Zahlen
                for(int i = 0; i < intArray.length; i++)
                    {
                        intArray[i] = i * 2;
                    }

                System.out.println("Ausgabe über Arrays.toString(): " + Arrays.toString(intArray));

                // Foreach-Schleife:
                // eignet sich besonders gut, um Arrays auszugeben oder anderweitig zu weiterzuverarbeiten.
                // Bei jeder Schleifeniteration wird der Inhalt einer Position im Array in die Variable kopiert
                // und danach im Schleifenkörper verarbeitet.
                // Die Schleife läuft immer vom ersten Element des Arrays bis zum letzten.

                System.out.println("Ausgabe über ForEach-Schleife: ");

                // for(Datentyp NameUmElementeAnzusprechen : Arrayname)
                for(int zahl : intArray)
                    {
                        System.out.print(zahl + " ");
                    }

                System.out.println("\n************************************************");

                String[] worte = new String[]{"Sonne", "Strand", "Meer", "Eis"};

                //Ausgabe des Arrays über die forEach
                for(String s : worte)
                    {
                        System.out.println("\t- " + s);
                    }

                System.out.println("\n************************************************");

                double[] kommazahlen = new double[]{1.1, 2.2, 3.3, 4.4, 5.5 };

                System.out.println("\nAusgabe des Arrays mit for-Schleife und Begrenzung auf 3 Zahlen");
                // in der for-Scheife kann definiert werden welche Elemente ausgegegben werden zb. 0 bis <3 dh. nur die ersten 3 Elemente
                for(int i = 0; i < 3 ; i++)
                    {
                        System.out.println(kommazahlen[i]);
                    }


                System.out.println("\nAusgabe des Arrays mit forEach-Schleife");
                // bei einer forEach wird immer das komplette Array durchlaufen und ausgegeben
                for(double element : kommazahlen)
                    {
                        System.out.println(element);
                    }

                System.out.println("\n************************************************");
                System.out.println("***** Verschachtelte Schleife ******************");
                System.out.println("************************************************");


        /* Ziel: kleines 1x1

        1 2 3 4 5 6 7 8 9 10
        2 4 6 8 10 12 14 16 18 20
        3 6 9 12 15 18 21 24 27 30
        ...

         */

                // Vorüberlegung:
                // Anstatt 10 Schleifen zu erstellen, von denen jede für eine bestimmte Zahlenreihe zuständig ist,
                // wäre es eleganter, wenn wir auch die Basis-Zahl in einer Schleife verarbeiten
                // Lösung: verschachtelte Schleife

                for (int reihe = 1; reihe<=10; reihe++)
                    {
                        System.out.println();
                        for(int basiszahl = 1; basiszahl<=10; basiszahl++)
                            {
                                System.out.printf("%3d  ",basiszahl*reihe); //rechtsbündige Ausgabe,
                                // 3 um 3-Stellen auszugeben, falls die Zahl weniger als 3 Stellen hat,
                                // wird sie davor mit Leerzeichen aufgefüllt
                                // System.out.printf("%d \t",  basiszahl*reihe); //linksbündige Ausgabe
                            }
                    }

                System.out.println("\n************************************************");
                System.out.println("***** Verschachtelte Verzweigungen *************");
                System.out.println("************************************************");

        /*
        Angenommen, wir möchten NICHT nur feststellen, ob eine Zahl < 100 ist, sondern zusätzlich, ob sie positiv ist.
        Hier bietet es sich an, zunächst auf < 100 zu prüfen und nur im Erfolgsfall eine weitere Prüfung vorzunehmen.
        Die neue Prüfung wird also innerhalb des Abfrage-Rumpfes platziert.
        */

                // Erweiterung der Prüfung auf gerade oder ungerade.

                int wert = 15;


                if(wert < 100)
                    {
                        if(wert%2 == 0)
                            {
                                System.out.print("Die Zahl ist gerade");
                                if (wert >= 0)
                                    {
                                        System.out.println(" und sie ist kleiner als 100 und positiv.");
                                    }
                                else
                                    {
                                        System.out.println(" und sie ist kleiner als 100 und negativ.");
                                    }
                            }
                        else
                            {
                                System.out.print("Die Zahl ist ungerade und");
                                if (wert >= 0)
                                    {
                                        System.out.println(" sie ist kleiner als 100 und positiv.");
                                    }
                                else
                                    {
                                        System.out.println(" sie ist Zahl ist kleiner als 100 und negativ.");
                                    }
                            }

                    }
                else
                    {
                        if(wert%2 == 0)
                            {
                                System.out.print("Die Zahl ist gerade und ");
                                System.out.println(" sie ist mindestens 100 oder größer.");
                            }
                        else
                            {
                                System.out.print("Die Zahl ist ungerade und ");
                                System.out.println(" sie ist mindestens 100 oder größer.");
                            }
                    }















            }

    }


