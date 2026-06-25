import java.time.LocalDate;

public class Person
    {
        // Der Begriff "Member":
        // Als "Member" bezeichnen wir alle Attribute, Felder, Methoden, Funktionen einer Klasse.

        // Statische Member haben wir bereits zu Beginn kennengelernt, ohne stärker darauf einzugehen.
        // Sie können ohne Objektverweis aufgerufen werden.
        // Statische Member sind objektübergreifend, also für alle Objekte (Instanzen) einer Klasse gültig.
        // Ein Beispiel dafür schauen wir uns morgen an.

        // Nicht-statische Member werden auch als Instanz-Member bezeichnet, da eine Instanz benötigt wird, um sie zu verwenden.
        // Abkapselung: Attribute sind nach Außen versteckt und nur über entsprechende Methoden zugänglich. (Geheimnisprinzip)
        // Dazu machen wir die Attribute "private".
        // Auf private Member kann nur in der Klasse zugegriffen werden, in der sie deklariert wurden.

        // Attribute (beschreibende Eigenschaften)
        // private oder public sind Zugriffsmodifizierer
        // private -> verhindert den Zugriff aus anderen Klassen
        // public -> erlaubt den Zugriff aus anderen Klassen
        private int id;
        private String name;
        private LocalDate geburtsdatum;  // LocalDate ist ein Datentyp, mit dem wir Datumsangaben speichern können.


        // Damit andere Klassen auf die Attribute dieser Klasse zugreifen können, stellen wir öffentliche Methoden bereit.
        // Diese Methoden werden allgemein als Getter und Setter bezeichnet und steuern den Zugriff auf die Attribute.

        // Schreibberechtigung vergeben
        // Setter-Methode
        // Bemerkungen zur Set-Methode:
        // 1) Sie benötigen einen Übergabewert (Parameter), der mitteilt, was zugewiesen werden soll. Der Typ entspricht normalerweise dem des privaten Attributes.
        // 2) Sie benötigen keinen Rückgabewert, denn mit der Setzung haben sie ihren Job erledigt.
        // 3) Auch sie sollten public sein, wobei es Situationen gibt, in denen das nicht der Fall ist.
        public void setName(String Name)
            {
                name = Name;
            }

        public void setId(int ID)
            {
                id = ID;
            }

        public void setGeburtsdatum(LocalDate Geburtsdatum)
            {
                geburtsdatum = Geburtsdatum;
            }

        // Leseberechtigung vergeben
        // Getter-Methoden
        // Bemerkungen zur Get-Methode:
        // 1) Sie sollte public sein, damit wir sie von Außen verwenden können.
        // 2) Sie müssen einen Rückgabewert liefern, dessen Typ in der Regel dem des privaten Attributes entspricht (hier also String)
        public String getName()
            {
                return name;
            }

        public int getID()
            {
                return id;
            }

        public LocalDate getGeburtsdatum()
            {
                return geburtsdatum;
            }

        // Methoden/ Funktionen
        public void tanzen()
            {
                System.out.println(name +" tanzt.");
            }

        public void sprechen(String blabla)
            {
                System.out.println(name +" sagt: " + blabla);
            }

        public void laufen()
            {
                System.out.println(name +" läuft.");
            }






    }

