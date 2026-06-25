
/*  Level 1

    Erzeugen Sie einen String mit einem beliebigen (netten) Text.
    Geben Sie diesen Text mithilfe einer foreach-Schleife zeichenweise
    aus.

    SOLLTEN Sie auf Probleme stoßen ...

    Nutzen Sie den "." an ihrem String und suchen Sie nach einer
    geeigneten Methode.
*/


public class Aufgabe1 {
    public static void main(String[] args)
        {
            String text = "I habe überhaupt keinen Schimmer, was ich da tue";

            for (char zeichen:text.toCharArray()){
                System.out.println(zeichen);

            }
        }
}