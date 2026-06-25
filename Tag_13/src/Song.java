public class Song
    {
        private String titel;
        private int dauerSekunden;
        private String interpret;

        //KONSTRUKTOR
        public Song(String titel, int dauerSekunden, String interpret){

            this.titel = titel;
            this.dauerSekunden = dauerSekunden;
            this.interpret = interpret;

        }
        //GETTERS und SETTERS

//        public void setTitel(String titel)
//            {
//                this.titel = titel;
//            }
//
//        public String getTitel()
//            {
//                return titel;
//            }
//        public void setDauerSekunden(int dauerSekunden)
//            {
//                this.dauerSekunden = dauerSekunden;
//        }
//        public int getDauerSekunden()
//            {
//            return dauerSekunden;
//        }
//        public void setInterpret(String interpret)
//            {
//                this.interpret = interpret;
//        }
//        public String getInterpret()
//            {
//                return interpret;
//            }

        //FUNKTION

        public void spielen()
            {
                int minuten = dauerSekunden / 60;
                int sekunden = dauerSekunden % 60;
                String zeit = String.format("%02d:%02d", minuten, sekunden);



                System.out.println("Track " + titel + " von " + interpret + ", der " + zeit + " dauert, wird abgespielt. ");
        }
    }
