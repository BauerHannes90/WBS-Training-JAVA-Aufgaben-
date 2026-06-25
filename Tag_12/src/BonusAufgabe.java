public class BonusAufgabe
    {
        public static void main(String[] args)
            {
                Auto auto1 = new Auto();
                auto1.setMarke("BMW");
                auto1.setFarbe("Rot");
                auto1.setBaujahr(1995);


                Auto auto2 = new Auto();
                auto2.setMarke("AUDI");
                auto2.setFarbe("Grün");
                auto2.setBaujahr(2016);

                System.out.println(auto1.getMarke());
                System.out.println(auto1.getFarbe());
                System.out.println(auto1.getBaujahr());


                auto1.fahren();
                auto1.hupen();










            }
    }
