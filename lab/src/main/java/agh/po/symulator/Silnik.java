package agh.po.symulator;

public class Silnik extends Komponent {


    int maxObroty;
    int obroty;

    public int getMaxObroty() {
        return maxObroty;
    }

    public Silnik(String producent, String model, double cena, double waga, int maxObroty) {
        super(producent, model, cena, waga);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public Silnik(String producent, String model, int maxObroty) {
        this(producent, model, 0.0, 0.0, maxObroty);
    }
    public Silnik(){

    }

    public void uruchom(){
        this.obroty=1000;

    }

    public void zatrzymaj(){
        this.obroty=0;

    }

    public void zmniejszObroty(int oIle){
        if(this.obroty>500){
            this.obroty=this.obroty-oIle;
        }
    }

    public void zwiekszObroty(int oIle){
        if(this.obroty<this.maxObroty){
            this.obroty=this.obroty+oIle;
        }
    }

    public int getObroty() {
        return obroty;
    }
}
