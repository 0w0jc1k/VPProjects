package Kontroler;

import Model.IModelMultikina;
import UrzadzeniaKasy.ITerminal;

/** PU05 Przyjęcie płatności przez terminal płatniczy. */
public class PrzyjeciePlatnosci extends Operacja {
    private IModelMultikina _model;
    private ITerminal _terminal;
    private double _cena;

    public PrzyjeciePlatnosci(IModelMultikina aModel, ITerminal aTerminal, double aCena) {
        super();
        this._model = aModel;
        this._terminal = aTerminal;
        this._cena = aCena;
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
