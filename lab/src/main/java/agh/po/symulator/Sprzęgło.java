package agh.po.symulator;

public class Sprzęgło extends Komponent{

    boolean stanSprzęgła;

    public Sprzęgło(String producent, String model) {
        super(producent, model);
        this.stanSprzęgła=false;
    }

    public Sprzęgło(String producent, String model, double cena, double waga) {
        super(producent, model, cena, waga);
        this.stanSprzęgła = false;
    }

    public Sprzęgło(){

    }

    public void wciśnij(){
        stanSprzęgła=true;
    }

    public void zwolnij(){
        stanSprzęgła=false;
    }

    public boolean isStanSprzęgła() {
        return stanSprzęgła;
    }
}
