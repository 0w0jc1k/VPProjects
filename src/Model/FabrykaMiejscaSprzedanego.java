package Model;

/** Metoda wytwórcza: opakowuje miejsce dekoratorem MiejsceSprzedane. */
public class FabrykaMiejscaSprzedanego implements IFabrykaMiejsca {
    private IMiejsce _miejsce;
    private String _dataSprzedaży;

    public FabrykaMiejscaSprzedanego(IMiejsce aMiejsce, String aDataSprzedaży) {
        this._miejsce = aMiejsce;
        this._dataSprzedaży = aDataSprzedaży;
    }

    public IMiejsce utwórzMiejsce(String aOpis) {
        throw new UnsupportedOperationException();
    }
}
