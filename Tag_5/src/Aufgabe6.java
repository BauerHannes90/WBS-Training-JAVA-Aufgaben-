import java.sql.SQLOutput;
import java.util.Scanner;

public class Aufgabe6
{
    public static void main(String[] args)
    {
        String name;
        int alter;

        Scanner scan = new Scanner(System.in);

        System.out.println("Gib den Namen ein: ");
        name = scan.nextLine();

        System.out.println("Wie alt bist du denn? ");
        alter = Integer.parseInt(scan.nextLine());



        if (alter < 25) {
        System.out.println(name + " bekommt einen Jugendrabatt! ");
        }
        else {
        System.out.println(name + "zahlt den regulären Preis! ");
        }

        scan.close();

    }
}
