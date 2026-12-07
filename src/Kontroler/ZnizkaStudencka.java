package Kontroler;

/** Ogniwo łańcucha zniżek: zniżka studencka. */
public class ZnizkaStudencka extends Znizka {

    protected boolean czyObsluguje(String aRodzaj) {
        throw new UnsupportedOperationException();
    }

    protected double cenaPoZnizce(double aCena) {
        throw new UnsupportedOperationException();
    }
}
