
import java.util.Scanner;

public class ForSchleife {

    public static void main(String[] args) {

/*
        int gesuchteZahl = 10;

        for (int i = 0; i < 100; i++) {

            if (i == gesuchteZahl){
                System.out.println("Treffer!");
                break;
            }
            else {
                System.out.println(i);
            }
        }

        int übergesprungeneZahl = 10;

        for (int i = 0; i < 100; i++){

            if(i == übergesprungeneZahl){
                System.out.println("Überspringen");
                continue;
            }
            System.out.println(i);
        }

    }

 */



/* DAS PIN-Code Programm



 */
        int eingabe;
        int pinRichtig = 5468;

        Scanner scan = new Scanner(System.in);
        System.out.println("Geben Sie bitte den PIN ein: ");
        eingabe = scan.nextInt();


        if (eingabe == pinRichtig) {
            System.out.println("Zugriff gewährt");
        }
        else {

            for (int versuch = 3; versuch > 0; versuch--){
                System.out.printf("Falscher PIN. Du hast noch %d Versuche: ", versuch);
                eingabe = scan.nextInt();
            }
            System.out.println("Gratulationen! Die Karte ist jetzt gesperrt! ");
        }

        }



}







