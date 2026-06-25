import java.util.Scanner;

public class WhileSchleife
{
    public static void main(String[] args)
    {


        int pin = 1234;

        Scanner scan = new Scanner(System.in);
        System.out.println("Geben Sie bitte den Pin ein: ");
        int eingabe = scan.nextInt();


        while (eingabe != pin) {

        System.out.println("Geben Sie bitte den Pin ein: ");
        eingabe = scan.nextInt();
        }

        System.out.println("PIN korrekt");




        scan.close();


    }
}
