package Model;

/** Metoda wytwórcza: opakowuje miejsce dekoratorem MiejsceZarezerwowane. */
public class FabrykaMiejscaZarezerwowanego implements IFabrykaMiejsca {
    private String _dataRezerwacji;
    private IMiejsce _miejsce;

    public FabrykaMiejscaZarezerwowanego(IMiejsce aMiejsce, String aDataRezerwacji) {
        this._miejsce = aMiejsce;
        this._dataRezerwacji = aDataRezerwacji;
    }

    public IMiejsce utwórzMiejsce(String aOpis) {
        throw new UnsupportedOperationException();
    }
}
