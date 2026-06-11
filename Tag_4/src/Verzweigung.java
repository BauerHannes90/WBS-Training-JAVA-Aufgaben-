import java.util.Scanner;

public class Verzweigung {

/*
    Verzweigungen sind ein grundlegendes Konzept in der Programmierung, das es ermöglicht, Entscheidungen im Code zu treffen und den Ablauf eines Programms
    basierend auf bestimmten Bedingungen zu steuern. Sie sind entscheidend für die Erstellung von Programmen, die auf unterschiedliche Eingaben oder Situationen
    reagieren können.

    Verzweigungen werden unterteilt in:
        If-Anweisung (mit optionalem Else)
        Switch-Anweisung

    Heute schauen wir uns die If-Anweisungen an.

    Wichtig für Verzweigungen ist das Verständnis der Booleschen Algebra. Anweisungen werden nur ausgeführt, wenn eine angegebene Bedingung oder
    ein angegebener logischer Ausdruck TRUE ergibt.

    Logische Ausdrücke können entweder direkt über boolean-Variablen definiert, oder mit den Vergleichsoperatoren formuliert werden.
    < kleiner
    <= kleiner oder gleich
    > größer
    >= größer oder gleich
    == gleich (equals)
    != nicht gleich
    Das Ausrufezeichen alleine steht für "not" und damit lassen sich logische Ausdrücke auch umkehren (invertieren).
    Beispiel: !(a > b)

    Komplexe logische Ausdrücke verwenden zusätzlich die logischen Operatoren && und ||.
    && (logisches UND): Dieser Operator gibt true zurück, wenn beide Operanden true sind.
        Beispiel: (a > b) && (c < d)

    || (logisches ODER): Dieser Operator gibt true zurück, wenn mindestens einer der Operanden true ist.
        Beispiel: (a > b) || (c < d)
 */

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int tag;
        int monat;

        System.out.print("Geben Sie bitte den Tag ein: ");
        tag = scan.nextInt();

        while (tag < 1 || tag > 31){

            System.out.println("Du Dümmerchen, so was gibt's ja nicht! ");
            System.out.println("Bitte enrneut eingeben: ");
            tag = scan.nextInt();

            }



        System.out.print("Geben Sie bitte den Monat ein: ");
        monat = scan.nextInt();

        while (monat < 1 || monat > 12){

            System.out.println("Du Dümmerchen, so was gibt's ja nicht! ");
            System.out.println("Bitte enrneut eingeben: ");
            monat = scan.nextInt();

            }


        System.out.print("Geben Sie bitte das Jahr ein: ");
        int jahr = scan.nextInt();
        System.out.println(jahr);

        scan.close();

        System.out.printf("Deutsche Datumdarstellung: ........... %d.%d.%d\n",tag, monat, jahr);
        System.out.printf("Amerikanische Datumdarstellung: ........... %d-%d-%d\n",jahr, monat, tag);


        scan.close();

    }




}