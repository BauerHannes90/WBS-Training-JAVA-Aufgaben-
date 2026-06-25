/* Level 3

    Auf einem Bauernhof leben 5 Ziegen, 3 Kühe und 10 Hühner
    Eine Ziege verbraucht 5 Ziegenfutter pro Tag.
    Eine Kuh verbraucht 10 Kuhfutter pro Tag.
    Ein Huhn verbraucht 2 Hühnerfutter pro Tag.

    Zum Programmstart gibt es von jedem Futter 100 Einheiten.

    Wir brauchen 3 Methoden:
    einTagVerstreicht()
    kontrolliereVorrat()
    fuelleVorratAuf()

    In einer Schleife, die 50 mal läuft, werden folgende Methoden aufgerufen.
    einTagVerstreicht() --> Die Tiere verbrauchen Futter
    kontrolliereVorrat() --> Der Futterbestand wird geprüft
    Sollte der Vorrat für ein Tier auf 0 oder kleiner 0 sinken, ruft kontrolliereVorrat()
    die Methode fuelleVorratAuf() und übergibt ihr, welches Futter aufgefüllt werden muss.

    Auf dem Bildschirm wird ausgegeben, wie sich der Futtervorrat über Zeit verändert und ggf.
    wieder aufgefüllt wird.
    Seit bei der Ausgabe so detailliert, wie möglich.

*/


public class Aufgabe6
    {
        static int ziegenFutter = 100;
        static int kuhFutter = 100;
        static int huhnFutter = 100;

        public static void main(String[] args)
            {
                for(int tag = 1; tag <= 50; tag++){
                    System.out.println("------------------");
                    System.out.println("Tag " + tag);
                    System.out.println();

                    einTagVerstreicht();
                    kontrolliereVorrat();
                }
            }

        static void einTagVerstreicht(){
            ziegenFutter = ziegenFutter - (5 * 5);
            kuhFutter = kuhFutter - (3 * 10);
            huhnFutter = huhnFutter - (10 * 2);



        }
        static void kontrolliereVorrat(){
            if (ziegenFutter <= 0){
                fuelleVorratAuf("Ziege");
            }
            if (kuhFutter <= 0){
                fuelleVorratAuf("Kuh");
            }
            if (huhnFutter <= 0){
                fuelleVorratAuf("Huhn");
            }
            System.out.println("Heute übrig geblieben: ");
            System.out.println("Ziegenfutter: " + ziegenFutter);
            System.out.println("Kuhfutter: " + kuhFutter);
            System.out.println("Huhnfutter: " + huhnFutter);
        }
        static void fuelleVorratAuf(String tier){
            System.out.println("ACHTUNG! Vorrat für " + tier + " ist leer! Der Vorrat wird aufgefüllt. ");

            if (tier.equals("Ziege")){
                ziegenFutter = 100;
            }
            if (tier.equals("Kuh")){
                kuhFutter = 100;
            }
            if (tier.equals("Huhn")){
                huhnFutter = 100;
            }

        }
    }
