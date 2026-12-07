package Kontroler;

import Model.IModelMultikina;
import UrzadzeniaKasy.IDrukarka;

/** PU10 Wydrukowanie biletu na drukarce biletów. */
public class WydrukowanieBiletu extends Operacja {
    private IModelMultikina _model;
    private IDrukarka _drukarka;
    private String _bilet;

    public WydrukowanieBiletu(IModelMultikina aModel, IDrukarka aDrukarka, String aBilet) {
        super();
        this._model = aModel;
        this._drukarka = aDrukarka;
        this._bilet = aBilet;
    }

    protected boolean wyslijDoUrzadzenia() {
        throw new UnsupportedOperationException();
    }

    protected void odnotujSukces() {
        throw new UnsupportedOperationException();
    }

    protected String komunikatBledu() {
        throw new UnsupportedOperationException();
    }
}
