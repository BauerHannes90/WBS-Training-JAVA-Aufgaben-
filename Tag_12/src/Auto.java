public class Auto
    {
        private String marke;
        private String farbe;
        private int baujahr;

        public String getMarke(){
            return marke;
        }
        public void setMarke(String marke){
            this.marke = marke;
        }
        public  String getFarbe(){
            return farbe;
        }
        public void setFarbe(String farbe){
            this.farbe = farbe;
        }
        public int getBaujahr(){
            return baujahr;
        }
        public void setBaujahr(int baujahr){
            this.baujahr = baujahr;
        }

        public void fahren(){
            System.out.println(marke + " fährt");
        }
        public void hupen(){
            System.out.println(marke + " hupt");
        }

    }
