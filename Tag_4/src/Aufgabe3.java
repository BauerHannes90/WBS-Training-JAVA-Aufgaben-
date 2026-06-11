
/* Level 1
    Das Programm soll entscheiden, ob ein Prüfling mindestens die Hälfte der maximalen Gesamtpunktzahl erreichte (und die Prüfung bestanden hat) oder
     ob es weniger Punkte waren (und er durchfiel).

    Zu diesem Zweck werden Gesamtpunktzahl und erreichte Punktzahl abgefragt.

    Anschließend soll der erreichte Prozentsatz ausgegeben werden, verbunden mit dem entsprechenden Zusatz „bestanden“ (oder „nicht bestanden“).

    Daraufhin endet das Programm.

    Erstellen Sie zuerst den Pseudocode und anschließend den passenden Java Code.
*/


import java.util.Scanner;

public class Aufgabe3
{
    public static void main(String[] args)
    {
        double score;
        double maxScore = 60;
        boolean bestanden;


        Scanner scan = new Scanner(System.in);
        System.out.print("Wie viele Punkte hast du bekommen? ");
        score = scan.nextDouble();
/*
        while(score > 60 || score < 0){
        System.out.println("Die Anzahl der Punkte darf nicht 60 übersreiten oder negativ sein! ");
        System.out.print("Wie viele Punkte hast du bekommen? ");
        score = scan.nextDouble();
        }
*/
        double prozentScore = score * 100 / maxScore;


        System.out.printf("Das entspricht %.2f%%: ", prozentScore);

        if (prozentScore >= 50){
        System.out.println("Bestanden");
        }
        else{
        System.out.println("Durchgefallen");
        }

        scan.close();



    }
}
