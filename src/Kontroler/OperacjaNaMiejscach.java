package Kontroler;

import Model.IModelMultikina;

public abstract class OperacjaNaMiejscach {
    protected IModelMultikina _model;
    private IRejestratorStanuMiejsc _rejestrator;
    protected String _seans;
    protected int[] _numeryMiejsc;

    public OperacjaNaMiejscach(IModelMultikina aModel, IRejestratorStanuMiejsc aRejestrator) {
        this._model = aModel;
        this._rejestrator = aRejestrator;
    }

    public void wykonaj() {
        throw new UnsupportedOperationException();
    }

    protected abstract void pobierzDane();

    protected abstract boolean sprawdzWarunek();

    protected boolean zatwierdz() {
        throw new UnsupportedOperationException();
    }

    protected abstract void zapiszOperacje();

    protected abstract String nowyStan();

    protected void poRejestracji() {
        throw new UnsupportedOperationException();
    }

    protected abstract String komunikatOdmowy();

    protected abstract String komunikatSukcesu();
}
