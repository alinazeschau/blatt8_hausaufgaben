package h1;

public class Bruch {
    public int zaehler;
    public int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }

    // Größter gemeinsamer Teiler (Euklidischer Algorithmus über Restbildung)
    private int ggT(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);

        if (x == 0) return y;
        if (y == 0) return x;

        while (y != 0) {
            int r = x % y;
            x = y;
            y = r;
        }
        return x;
    }

    // kürzt den Bruch mithilfe von ggT und speichert Ergebnis in zaehler/nenner
    public void shorten() {
        int g = ggT(zaehler, nenner);
        if (g != 0) {          // vermeidet Division durch 0 im Sonderfall (0/0)
            zaehler /= g;
            nenner /= g;
        }
    }

    // Wertgleichheit zweier Brüche (Kreuzmultiplikation)
    public boolean hasSameValueAs(Bruch b) {
        if (b == null) return false;
        return (long) this.zaehler * (long) b.nenner == (long) b.zaehler * (long) this.nenner;
    }
}
