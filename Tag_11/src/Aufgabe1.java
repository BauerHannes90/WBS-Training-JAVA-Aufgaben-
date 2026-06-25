import java.util.Scanner;

public class Aufgabe1
    {



        static void countdown(int start)
            {
            int i = start;
            while (i >= 0) {
                System.out.println(i);
                i--;
            }
            System.out.println("Rakete startet! ");


        }

        public static void main(String[] args)
            {
                Scanner scan = new Scanner(System.in);
                System.out.println("Wo fangen wir den Countdown? ");
                int start = scan.nextInt();
                countdown(start);
            }



    }
