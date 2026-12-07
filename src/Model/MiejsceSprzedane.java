package Model;

/** Dekorator: miejsce sprzedane (dodaje datę sprzedaży). */
public class MiejsceSprzedane extends DekoratorMiejsca {
    private String _dataSprzedaży;

    public MiejsceSprzedane(IMiejsce aMiejsce, String aDataSprzedaży) {
        super(aMiejsce);
        this._dataSprzedaży = aDataSprzedaży;
    }

    public boolean czyDostepne() {
        throw new UnsupportedOperationException();
    }

    public String opisz() {
        throw new UnsupportedOperationException();
    }
}
