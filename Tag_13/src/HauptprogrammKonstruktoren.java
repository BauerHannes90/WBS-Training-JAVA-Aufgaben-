import javax.management.monitor.CounterMonitor;

public class HauptprogrammKonstruktoren
    {
        public static void main(String[] args)
            {
                //Objekt instanziieren / Objekt erzeugen
                Computer pc1 = new Computer(32); //Konstruktor 1
                Computer pc2 = new Computer(64, "Nico"); // Konsturktor 2

                // Alle Attribute sind auf private gesetzt und somit können
                // sie nicht direkt mit Werten befüllt werden

                pc1.setArbeitsspeicher(16); // Wert über SetterMethode gesetzt und überschrieben
                System.out.println("Arbeitsspeicher: " + pc1.getArbeitsspeicher());
                System.out.println("Name des Besitzers von PC1: " + pc1.getBesitzer());

                System.out.println("Arbeitsspeicher pc2: " + pc2.getArbeitsspeicher());
                System.out.println("Name Besitzer pc2: " + pc2.getBesitzer());
                // Ziel_ jedes Mal wenn ein neuer Computer erzeugt wird, soll dies gezählt werden

                Computer pc3 = new Computer(128, "Hannes");
                Computer pc4 = new Computer(8, "Anna");


                System.out.println("Wie viele Computer wurden erzeuget? Antwort: " + pc1.computerZähler);













            }
    }

