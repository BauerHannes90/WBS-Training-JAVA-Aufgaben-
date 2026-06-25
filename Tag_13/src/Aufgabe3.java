public class Aufgabe3
    {
        public static void main(String[] args)
            {
                Person[] personen = new Person[25];

                //dann erzeugen wir 25 Personen mit einer FOR-SCHLEIFE
                for (int i = 0; i < 25;i++)
                {
                    personen[i] = new Person();
                }

                //Alle Personen kriegen jetzt zufällig einen Namen

                for (int i = 0; i < personen.length; i++)
                {
                    personen[i].ausgabe();

                }

            }
    }
