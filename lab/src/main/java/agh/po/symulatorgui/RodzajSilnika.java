package agh.po.symulatorgui;

import agh.po.symulator.Silnik;

public enum RodzajSilnika {
    HEMI_V8("6.2L HEMI V8", 65000.0, 290.0, 6500),
    PREDATOR_V8("5.2L Predator V8", 58000.0, 275.0, 7500),
    BENZYNOWY("Benzynowy 1.6", 6000.0, 120.0, 6500),
    DIESEL("Diesel 2.0 TDI", 9500.0, 165.0, 4500);

    private final String nazwa;
    private final double cena;
    private final double waga;
    private final int maxObroty;

    RodzajSilnika(String nazwa, double cena, double waga, int maxObroty) {
        this.nazwa = nazwa;
        this.cena = cena;
        this.waga = waga;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik("Custom", nazwa, cena, waga, maxObroty);
    }

    @Override
    public String toString() {
        return nazwa + " (" + maxObroty + " RPM)";
    }
}