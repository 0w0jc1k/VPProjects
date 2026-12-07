package Kontroler;

/** Ogniwo łańcucha zniżek: zniżka ulgowa. */
public class ZnizkaUlgowa extends Znizka {

    protected boolean czyObsluguje(String aRodzaj) {
        throw new UnsupportedOperationException();
    }

    protected double cenaPoZnizce(double aCena) {
        throw new UnsupportedOperationException();
    }
}
