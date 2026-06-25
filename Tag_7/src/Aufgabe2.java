/*  Level 2

	Folgender Code soll in JAVA erstellt werden:

	Es werden jede Stunde Temperaturen einer Wetterstation gespeichert.
	Es soll der Durchschnitt und die größte und kleinste Temperatur ermittelt und ausgegeben werden.

	Erzeugen Sie dazu ein Array mit 10.000 ganzen Zufallszahlen in einem sinnvollen Temperaturbereich.

	Das Programm soll den Durchschnitt, das Maximum und das Minimum ermitteln und ausgeben.

	Erstellen Sie zuerst den Pseudocode und anschließend den passenden Java Code.


*/



import java.util.Random;

public class Aufgabe2
{
    public static void main(String[] args)
    {
        Random rand = new Random();

        int[] Temp =  new int[20];

        for(int i = 0; i < Temp.length; i++) {
        Temp[i] = rand.nextInt(-10,20);  // sinnvoller Temperaturbereich: von -10 bis +19
        }

        int summe = 0;
        int min = Temp[0];
        int max = Temp[0];

        for (int grad: Temp) {
        summe += grad;
        if (grad < min) {
        min = grad;
        }
        if(grad > max) {
        max = grad;
        }

        }



        double durchschnitt = (double) summe / Temp.length;

        System.out.println("Durchschnitt: " + durchschnitt);
        System.out.println("Minimum: " + min);
        System.out.println("Maximum: " + max);



    }
}
