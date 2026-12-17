package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent {
    Sprzęgło sprzęgło;

    int aktualnyBieg;
    int iloscBiegow;

    public int getIloscBiegow() {
        return iloscBiegow;
    }
    public SkrzyniaBiegów(String producent, String model, double cena, double waga, int iloscBiegow, Sprzęgło sprzęgło) {
        super(producent, model, cena, waga);
        this.aktualnyBieg = 0;
        this.iloscBiegow = iloscBiegow;
        this.sprzęgło = sprzęgło;
    }

    public SkrzyniaBiegów(String producent, String model, int iloscBiegow, Sprzęgło sprzęgło) {
        this(producent, model, 0.0, 0.0, iloscBiegow, sprzęgło);
    }

    public int getAktualnyBieg() {
        return aktualnyBieg;
    }

    public void zwiększBieg() {
        if (!sprzęgło.isStanSprzęgła()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg = aktualnyBieg + 1;
        }
    }

    public void zmniejszBieg() {
        if (!sprzęgło.isStanSprzęgła()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg = aktualnyBieg - 1;
        }
    }


    public Sprzęgło getSprzęgło() {
        return sprzęgło;
    }

}
