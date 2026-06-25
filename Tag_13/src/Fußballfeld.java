public class Fußballfeld
    {
        //ATTRIBUTE

       private int länge;
       private int breite;
       private boolean istDfbTaublich;

        //KONSTRUKTOR

        public Fußballfeld(int länge, int breite)
            {
                this.länge = länge;
                this.breite = breite;

                if(breite >= 45 && breite <= 55 && länge >= 90 && länge <= 100)
                {
                    this.istDfbTaublich = true;
                }
                else
                {
                    this.istDfbTaublich = false;
                }
        }

        //SETTERS und GETTERS

//        public void setLänge(){
//            this.länge = länge;
//        }
//        public void setBreite(){
//            this.breite = breite;
//        }
//        public void setDfbTaublich(){
//            this.istDfbTaublich = istDfbTaublich;
//        }
//        public int getLänge(){
//            return länge;
//        }
//        public int getBreite(){
//            return breite;
//        }
//        public boolean istDfbTaublich(){
//            return istDfbTaublich();
//        }

        //FUNKTION

        public void zeigeAlle()
            {
                System.out.println("Länge: " + länge);
                System.out.println("Breite: " + breite);
                System.out.println("DFB-Tauglichkeit: " + istDfbTaublich);

        }




    }
