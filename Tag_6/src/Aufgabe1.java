import java.util.Scanner;

public class Aufgabe1 {
    public static void main(String[] args) {

        int zahl;

        for (zahl = 0; zahl < 10; zahl++){
            if(zahl % 2 == 0){
                System.out.println("Die Zahl " + zahl + " ist gerade.");
            }
            else{
                System.out.println("Die Zahl " + zahl + " ist ungerade");
            }

        }

    }
}
