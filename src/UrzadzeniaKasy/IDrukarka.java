package UrzadzeniaKasy;

/** Usługa drukarki biletów (interfejs urządzeń kasy używany przez Kontroler). */
public interface IDrukarka {

    /** Drukuje bilet. Zwraca true, gdy druk się powiódł. */
    public boolean drukuj(String aBilet);
}
