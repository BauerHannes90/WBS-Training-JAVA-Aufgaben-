public class Computer
    {
        //Attribute
        private int arbeitsspeicher;
        private String besitzer;


        //Beispiel für Static: ein Instanzzähler: Jedes mal, wenn wir ein neues Objjekt erzeugen, wird der Zähler erhöht.
        // Dieser Zähler ist dann für alle Objekte der Klasse gleich, er gilt also für die ganze Klasse. (NICHT auf Objektebene)

        public static int computerZähler = 0;


        // Methoden
        public void setArbeitsspeicher(int arbeitsspeicher)
            {
                // this benötigen wir nur falls die Variable den gleichen
                // namen wie der Übergabeparameter hat
                this.arbeitsspeicher = arbeitsspeicher;
            }

        public int getArbeitsspeicher()
            {
                return arbeitsspeicher;
            }

        public void setBesitzer(String besitzer)
            {
                this.besitzer = besitzer;
            }

        public String getBesitzer()
            {
                return besitzer;
            }

        // Konstruktor
        // Konstruktoren heißen in Java exakt wie die Klasse.
        // In der Regel sind sie 'public'
        // Konstruktoren haben KEINEN Rückgabewert (auch nicht void)
        // Konsturktoren können Übergabeparameter besitzen und
        // machen somit Felder zu Pflichtfeldern/Pflichtangaben
        // 1. eigener Konsturktor erwartet nur einen Übergabewert 'int arbeitsspeicher'
        public Computer(int arbeitsspeicher)
            {
                //Doppelter Code soll immer vermieden werden. Da beide Konstruktoren diese Codezeile beinhalten,
                // lösen wir das über Konstruktorverkettung
                // this.arbeitsspeicher = arbeitsspeicher;

                this(arbeitsspeicher, "kein Besitzername bekannt"); //Konsturkorverkettung, 2. Konsturktor wird aufgerufen und mit Werten befüllt
            }

        //2. Konstruktor
        // erwartet zwei Übergabewerte 'int arbeitsspeicher' und 'String besitzer'
        // Methodenüberladung! Gleicher Name
        // aber andere Übergabeparamter oder andere Anzahl an Übergabeparamtern
        public Computer(int arbeitsspeicher, String besitzer)
            {
                this.arbeitsspeicher = arbeitsspeicher;
                this.besitzer = besitzer;
                //Der Computerzähler wird jedes mal, wenn dieser
                // Konstruktor aufgerufen wird um eins hochgezählt
                computerZähler++;
            }


    /*
    Falls wir keinen Konsturkor selbst schreiben liegt unsichtbar im Hintergrund immer der
    Standardkonstuktor, dieser sieht so aus:
       public Computer()
       {
       }

     */





    }
