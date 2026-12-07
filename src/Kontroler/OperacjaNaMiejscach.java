package Kontroler;

import Model.IModelMultikina;

/**
 * Wzorzec Metoda szablonowa: wspólny algorytm przypadków użycia zmieniających stan miejsc
 * (rezerwacja, anulowanie, sprzedaż, zwrot). Algorytm to wykonaj(); kroki są chronione
 * i implementowane w podklasach.
 */
public abstract class OperacjaNaMiejscach {
    protected IModelMultikina _model;
    private IRejestratorStanuMiejsc _rejestrator;
    protected String _seans;
    protected int[] _numeryMiejsc;

    public OperacjaNaMiejscach(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator) {
        this._model = aModel;
        this._rejestrator = aRejestrator;
    }

    /** Metoda szablonowa: kolejność kroków jest stała. */
    public void wykonaj() {
        throw new UnsupportedOperationException();
    }

    protected abstract void pobierzDane();

    protected abstract boolean sprawdzWarunek();

    /** Krok z implementacją domyślną (hak): zatwierdzenie operacji przez Sprzedawcę. */
    protected boolean zatwierdz() {
        throw new UnsupportedOperationException();
    }

    protected abstract void zapiszOperacje();

    protected abstract String nowyStan();

    /** Krok z implementacją domyślną (hak): działania po zarejestrowaniu zmiany stanu (PU11). */
    protected void poRejestracji() {
        throw new UnsupportedOperationException();
    }

    protected abstract String komunikatOdmowy();

    protected abstract String komunikatSukcesu();
}
