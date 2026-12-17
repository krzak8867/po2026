package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Pozycja() {
        this(0, 0);
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }

    public boolean rowna(Pozycja inna) {
        if (inna == null) return false;
        double eps = 1e-2;
        return Math.abs(this.x - inna.x) < eps && Math.abs(this.y - inna.y) < eps;
    }

    public void przemiesc(double dt, double predkosc, Pozycja cel) {
        if (predkosc <= 0 || cel == null) return;

        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double krok = predkosc * dt;

        if (odleglosc <= krok) {
            this.x = cel.x;
            this.y = cel.y;
        } else {
            this.x += (dx / odleglosc) * krok;
            this.y += (dy / odleglosc) * krok;
        }
    }
}