
/*

* Schreiben Sie eine Methode, die prüft, ob das übergebene Jahr ein Schaltjahr ist und das Ergebnis als Boolean zurückgibt.
 *
 * Durch 4 ohne Rest teilbare Jahre sind normalerweise Schaltjahre.
 * Durch 100 ohne Rest teilbare Jahre sind keine Schaltjahre
 * Durch 400 ohne Rest teilbare Jahre sind doch Schaltjahre

*/



import java.util.Scanner;

public class Aufgabe3
    {
        static boolean schaltjahrÜberprüfer(int jahr){
           if(jahr % 400 == 0){
               return true;
           }
           else if (jahr % 100 == 0){
                return false;
           }
           else if(jahr % 4 == 0) {
                return true;
            }
           else {
               return false;
            }
        }

        public static void main(String[] args)
            {
                int jahr = 0;
                boolean istSchaltjahr = schaltjahrÜberprüfer(jahr);

                Scanner scan = new Scanner(System.in);
                System.out.print("Jahr eingeben: ");
                jahr = scan.nextInt();

                if (istSchaltjahr){
                    System.out.printf("Das Jahr %d ist ein Schaltjahr", jahr);
                }
                else {
                    System.out.printf("Das Jahr %d ist kein Schaltjahr",jahr);
                }
            }
    }
