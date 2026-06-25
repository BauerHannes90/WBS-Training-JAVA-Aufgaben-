public class Song {
    private String titel;
    private int dauerSekunden;
    private String interpret;

    public String getTitel(){
        return titel;
    }

    public void setTitel(String neuerTitel){
        titel = neuerTitel;
    }

    public int getDauerSekunden()
        {
            return dauerSekunden;
        }
    public void setDauerSekunden(int neueDauer){
        dauerSekunden = neueDauer;
    }
    public String getInterpret(){
        return interpret;
    }
    public void setInterpret(String neuInterpret){
        interpret = neuInterpret;
    }
    public void spielen(){
        int minuten = dauerSekunden / 60;
        int sekunden = dauerSekunden % 60;

        String zeit = String.format("%02d:%02d", minuten, sekunden);

        System.out.println("Titel: " + titel);
        System.out.println("Interpret: " + interpret);
        System.out.println("Dauer: " + zeit);
    }
}

