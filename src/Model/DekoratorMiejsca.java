package Model;

/** Wzorzec Dekorator: abstrakcja opakowania miejsca; dodaje do miejsca opis stanu (rezerwacja, sprzedaż). */
public abstract class DekoratorMiejsca implements IMiejsce {
    protected IMiejsce _miejsce;

    public DekoratorMiejsca(IMiejsce aMiejsce) {
        this._miejsce = aMiejsce;
    }

    public abstract String opisz();

    public boolean czyDostepne() {
        throw new UnsupportedOperationException();
    }

    public int[] dajNumery() {
        throw new UnsupportedOperationException();
    }
}
