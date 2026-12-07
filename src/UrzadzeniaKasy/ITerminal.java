package UrzadzeniaKasy;

/** Usługa terminala płatniczego (interfejs urządzeń kasy używany przez Kontroler). */
public interface ITerminal {

    /** Przekazuje kwotę do terminala. Zwraca true, gdy płatność została zaakceptowana. */
    public boolean przyjmijPlatnosc(double aCena);
}
