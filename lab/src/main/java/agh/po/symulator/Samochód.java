package agh.po.symulator;
import java.util.ArrayList;
import java.util.List;

public class Samochód extends Thread {
    boolean stanWłączenia;
    String nrRej;
    String model;
    int predkoscMax;
    Silnik silnik;
    SkrzyniaBiegów skrzyniaBiegów;
    Pozycja aktualnaPozycja;

    public Samochód(String nrRej, String model, int predkoscMax, Silnik silnik, SkrzyniaBiegów skrzyniaBiegów, Pozycja aktualnaPozycja ) {
        this.skrzyniaBiegów=skrzyniaBiegów;
        this.silnik=silnik;
        this.nrRej = nrRej;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.skrzyniaBiegów = skrzyniaBiegów;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWłączenia = false;
        this.stanWłączenia = false;
        setDaemon(true);
        start();
    }

    public int getPredkoscMax() {
        return predkoscMax;
    }

    public Samochód(){

    }


    private final List<SamochodListener> listeners = new ArrayList<>();

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    private volatile Pozycja cel;

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1;
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                aktualnaPozycja.przemiesc(dt, getAktPredkosc(), docelowa);
                notifyListeners();
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }


    public void włącz() {
        silnik.uruchom();
        this.stanWłączenia = true;
        notifyListeners();
    }

    public void wyłącz() {
        silnik.zatrzymaj();
        skrzyniaBiegów.aktualnyBieg = 0;
        this.stanWłączenia = false;
        notifyListeners();
    }

    public void zwiekszBieg() {
        skrzyniaBiegów.zwiększBieg();
        notifyListeners();
    }

    public void zmniejszBieg() {
        skrzyniaBiegów.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty(int oIle) {
        silnik.zwiekszObroty(oIle);
        notifyListeners();
    }

    public void zmniejszObroty(int oIle) {
        silnik.zmniejszObroty(oIle);
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzyniaBiegów.getSprzęgło().wciśnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzyniaBiegów.getSprzęgło().zwolnij();
        notifyListeners();
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegów getSkrzyniaBiegów() {
        return skrzyniaBiegów;
    }


    public String getModel() { return model; }
    public String getNrRej() { return nrRej; }
    // Jeśli masz metodę obliczającą prędkość (np. getAktPredkosc()), zostaw ją; jeśli nie, dodaj np.:
    public double getAktPredkosc() {
        if (!stanWłączenia || skrzyniaBiegów.getAktualnyBieg() == 0) return 0;
        return (silnik.getObroty() / (double) silnik.maxObroty) * predkoscMax; // przykładowy wzór, jeśli nie masz własnego
    }
    public double getWaga() {
        return silnik.getWaga() + skrzyniaBiegów.getWaga() + skrzyniaBiegów.getSprzęgło().getWaga();
    }


    public static void main(String[] args) {
        Sprzęgło sprzeglo = new Sprzęgło("Mopar", "Heavy-Duty");
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("ZF", "TorqueFlite 8HP90", 8, sprzeglo);
        Silnik silnik = new Silnik("Chrysler / Stellantis", "6.2L HEMI V8 High-Output D170", 6500);
        Pozycja pozycja = new Pozycja(0, 0);

        Samochód s = new Samochód("KR 1025HP", "Dodge Challenger SRT Demon 170", 330, silnik, skrzynia, pozycja);

        s.włącz();

        // Zmiana biegów
        s.skrzyniaBiegów.sprzęgło.wciśnij();
        s.skrzyniaBiegów.zwiększBieg();
        s.skrzyniaBiegów.zwiększBieg();
        s.skrzyniaBiegów.zmniejszBieg();
        s.skrzyniaBiegów.sprzęgło.zwolnij();

        // Wyświetlenie danych zgodnych ze schematem
        System.out.println("=== DANE SAMOCHODU ===");
        System.out.println("Model: " + s.model);
        System.out.println("Nr rejestracyjny: " + s.nrRej);
        System.out.println("Prędkość max: " + s.predkoscMax + " km/h");
        System.out.println("Silnik (producent i model): " + s.silnik.getProducent() + " - " + s.silnik.getModel());
        System.out.println("Skrzynia (producent i model): " + s.skrzyniaBiegów.getProducent() + " - " + s.skrzyniaBiegów.getModel());
        System.out.println("Sprzęgło (producent i model): " + s.skrzyniaBiegów.sprzęgło.getProducent() + " - " + s.skrzyniaBiegów.sprzęgło.getModel());

        System.out.println("\n=== AKTUALNY STAN ===");
        System.out.println("Stan włączenia: " + s.stanWłączenia);
        System.out.println("Obroty silnika: " + s.silnik.obroty + " obr./min");
        System.out.println("Aktualny bieg: " + s.skrzyniaBiegów.aktualnyBieg);
        System.out.println("Sprzęgło wciśnięte: " + s.skrzyniaBiegów.sprzęgło.isStanSprzęgła());
        System.out.println("Pozycja: " + s.getAktPozycja().getPozycja());
    }

    @Override
    public String toString() {
        return model + " (" + nrRej + ")";
    }

}
