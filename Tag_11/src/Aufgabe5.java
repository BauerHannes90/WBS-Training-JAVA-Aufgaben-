/*  Level 3

    Ein Schneider produziert Hemden, Blusen, Hosen und Röcke.
    Pro Tag schafft er 15 unterschiedliche Kleidungsstücke (zufällig)
    Er arbeitet von Montag bis Freitag.

    Die Produktion findet in einer eigenen Methode statt.
    Die Ausgabe (in der gleichen Methode), welche Kleidung hergestellt wurde
    soll tageweise erfolgen.

    Beispiel:

    Montag
    ---------------
    Hemden: 3
    Blusen: 7
    Hosen: 2
    Röcke: 3

    Dienstag
    ---------------
    ... usw.

*/


import java.util.Random;

public class Aufgabe5
    {
        public static void main(String[] args)
            {
                produktion();
            }
        static void produktion(){
            Random rand = new Random();

            String[] tage = {"Montag", "Dienstag", "Mittwoch", "Donnerstag", "Freitag"};

            for (String tag:tage){
                int hemden = 0;
                int blusen = 0;
                int hosen = 0;
                int röcke = 0;

                for (int i = 1; i <=15; i++){
                    int zufall = rand.nextInt(4);

                    if (zufall == 0){
                        hemden++;
                    }
                    else if (zufall == 1){
                        blusen++;
                    }
                    else if (zufall == 2){
                        hosen++;
                    }
                    else {
                        röcke++;
                        }
                }
                System.out.println(tag);
                System.out.println();
                System.out.println("Hemden: " + hemden);
                System.out.println("Blusen: " + blusen);
                System.out.println("Hosen: " + hosen);
                System.out.println("Röcke: " + röcke);
                System.out.println("--------------------");
            }

            }


    }
